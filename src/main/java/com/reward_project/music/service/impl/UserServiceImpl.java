package com.reward_project.music.service.impl;

import com.reward_project.music.controller.cmd.UserLoginCmd;
import com.reward_project.music.controller.cmd.UserRegisterCmd;
import com.reward_project.music.entity.User;
import com.reward_project.music.entity.UserToken;
import com.reward_project.music.enums.UserStatusEnum;
import com.reward_project.music.exception.*;
import com.reward_project.music.integration.EmailIntegration;
import com.reward_project.music.mapper.UserMapper;
import com.reward_project.music.repository.InterestTagRepository;
import com.reward_project.music.repository.RegisterCodeRepository;
import com.reward_project.music.repository.UserTokenRepository;
import com.reward_project.music.service.UserService;
import com.reward_project.music.service.producer.RegisterSuccessProducer;
import jdk.jfr.SettingControl;
import org.apache.commons.codec.binary.StringUtils;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;


@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private EmailIntegration emailIntegration;

    @Autowired
    private RegisterCodeRepository registerCodeRepository;

    @Autowired
    private UserTokenRepository userTokenRepository;

    @Autowired
    private RegisterSuccessProducer registerSuccessProducer;

    @Autowired
    private InterestTagRepository interestTagRepository;

    Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    @Transactional
    public void register(UserRegisterCmd userRegisterCmd) {
        // 1. 检查用户是否存在
        // 查询结果单独取出 提高复用性
        User user = userMapper.queryByName(userRegisterCmd.getName());
        if(user != null) {
            throw new UserExistentException("该用户已存在");
        }
        // 2. cmd中参数校验
        // 3. 插入用户记录
        User newUser = buildUser((userRegisterCmd));
        userMapper.add(newUser);
        // 4. 发验证码邮件 让用户进行激活
        emailIntegration.sendRegisterCode(newUser);
    }

    @Override
    public void activate(int userId, String registerCode) {
        // 1. 检查registerCode长度，类型
        if(registerCode.length() != 6) {
            throw new RegisterCodeInvalidException("验证码不合法");
        }
        for(int i = 0; i < registerCode.length(); i++) {
            if(!Character.isDigit(registerCode.charAt(i))) {
                throw new RegisterCodeInvalidException("验证码不合法");
            }
        }
        // 2. 查看用户状态是否已激活
        User user = userMapper.queryById(userId);
        if(user.getStatus().equals(UserStatusEnum.ACTIVE.getCode()) || user.getStatus().equals(UserStatusEnum.DEACTIVE.getCode())) {
            throw new RepeatActivateException("用户无法激活");
        }
        // 3. 验证码是否正确
        String registerCode1 = registerCodeRepository.getRegisterCode(user.getName());
        if(registerCode1 == null || !StringUtils.equals(registerCode1, registerCode)) {
            throw new RegisterCodeErrorException("验证码错误，激活失败");
        }
        user.setStatus(UserStatusEnum.ACTIVE.getCode());
        userMapper.update(user);
        registerSuccessProducer.sender(user);
    }

    @Override
    public void resendRegisterCode(int userId) {
        User user = userMapper.queryById(userId);
        emailIntegration.sendRegisterCode(user);
    }

    private User buildUser(UserRegisterCmd userRegisterCmd) {
        User newUser = new User();
        newUser.setName(userRegisterCmd.getName());
        newUser.setAge(userRegisterCmd.getAge());
        // 密码加密
        // 稳定加密：每次加密的密码一样
        String encryptedPassword = DigestUtils.md5Hex(userRegisterCmd.getPassword());
        newUser.setPassword(encryptedPassword);
        newUser.setEmail(userRegisterCmd.getEmail());
        newUser.setGender(userRegisterCmd.getGender());
        newUser.setInterest(userRegisterCmd.getInterest());
        newUser.setStatus(UserStatusEnum.INIT.getCode());
        return newUser;
    }

    @Override
    public void login(UserLoginCmd userLoginCmd) {
        String userName = userLoginCmd.getName();
        UserToken userToken = userTokenRepository.getToken(userName);
        User user = userMapper.queryByName(userName);
        String encryptedPassword = DigestUtils.md5Hex(userLoginCmd.getPassword());
        if(userToken != null) {
            logger.warn(String.format("用户%s已登录，请勿重复登录", userToken.getName()));
            return;
        }
        if(user == null) {
            throw new UserNotExistException("用户不存在");
        } else if(!user.getStatus().equals(UserStatusEnum.ACTIVE.getCode())) {
            throw new UserStatusErrorException("用户状态异常");
        } else if(!encryptedPassword.equals(user.getPassword())) {
            throw new UserPasswordErrorException("用户密码错误");
        } else {
            userTokenRepository.setToken(userName, buildUserToken(user));
            logger.info(String.format("用户%s登录成功", user.getName()));
        }
    }


    private UserToken buildUserToken(User user) {
        UserToken userToken = new UserToken();
        userToken.setId(user.getId());
        userToken.setName(user.getName());
        userToken.setPassword(user.getPassword());
        userToken.setAge(user.getAge());
        userToken.setGender(user.getGender());
        userToken.setEmail(user.getEmail());
        userToken.setInterest(user.getInterest());
        userToken.setLoginTime(new Date());
        userToken.setStatus(user.getStatus());
        return userToken;
    }

    @Override
    @Transactional
    public void addTags(String userName, String... tags) {
        // 只有在注册和登录时需要从mapper层面判断user是否存在
        // 其他场景均判断token是否在有效期内
        UserToken token = userTokenRepository.getToken(userName);
        if(token == null) {
            throw new UserNotLoginException(String.format("用户%s尚未登录", userName));
        }
        User user = userMapper.queryByName(userName);
        // StringBuilder和String不一样
//        StringBuilder tagStr = new StringBuilder();
//        for(String tag : tags) {
//            tagStr.append(tag).append(",");
//        }
//        tagStr.deleteCharAt(tagStr.length()-1);
//        user.setInterest(tagStr.toString());
//        userMapper.update(user);

        // 兴趣加入缓存
        for(String tag : tags) {
            interestTagRepository.add(tag, user.getId());
        }
    }

    @Override
    public void removeTags(String userName, String... tags) {
        User user = userMapper.queryByName(userName);
        // 删除缓存中对应tag中的userId
        for(String tag : tags) {
            interestTagRepository.delete(tag, user.getId());
        }
    }


    @Override
    @Transactional
    public void updateTags(String userName, String... tags) {
        // s1，s2分别为现在tags和更新后的tags，s1-s2为将要移除的tags，s2-s1是将要增加的tags
        User user = userMapper.queryByName(userName);
        String existingTagsStr = user.getInterest();
        // 只有hashset支持求交集 并集
        String[] existingTags = existingTagsStr.split(",");
        Set<String> existingTagsSet = converToSet(existingTags);
        Set<String> updatedTagsSet = converToSet(tags);
        // 更新数据库中的interest
        String updatedTagsStr = buildTags(tags);
        user.setInterest(updatedTagsStr);
        userMapper.update(user);

        // 更新缓存
        // 创建副本
        Set<String> toRemoveTags = new HashSet<>(existingTagsSet);
        Set<String> toAddTags = new HashSet<>(updatedTagsSet);
        // 待删除的tags
        toRemoveTags.removeAll(updatedTagsSet);
        // 待添加的tags
        toAddTags.removeAll(existingTagsSet);
        // 添加tags
        String[] toAddTagsArray = toAddTags.toArray(new String[0]);
        addTags(userName, toAddTagsArray);
        // 删除tags
        String[] toRemoveTagsArray = toRemoveTags.toArray(new String[0]);
        removeTags(userName, toRemoveTagsArray);
    }

    private String buildTags(String[] tags) {
        if(tags.length == 0) {
            return "";
        }
        StringBuilder tagsStr = new StringBuilder();
        for(String tag: tags) {
            tagsStr.append(tag).append(",");
        }
        tagsStr.deleteCharAt(tagsStr.length() - 1);
        return tagsStr.toString();
    }

    private Set<String> converToSet(String[] tags) {
        Set<String> tagsSet = new HashSet<>();
        for(String tag : tags) {
            tagsSet.add(tag);
        }
        return tagsSet;
    }
}
