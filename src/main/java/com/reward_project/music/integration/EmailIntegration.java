package com.reward_project.music.integration;

import com.reward_project.music.entity.User;
import com.reward_project.music.exception.EmailFailedException;
import com.reward_project.music.mapper.UserMapper;
import com.reward_project.music.repository.RegisterCodeRepository;
import com.reward_project.music.util.TimeCalculateUtil;
import com.reward_project.music.util.TimeConvertUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Random;
@Repository
public class EmailIntegration {
    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private RegisterCodeRepository registerCodeRepository;

    @Autowired
    private UserMapper userMapper;

    Logger logger = LoggerFactory.getLogger(EmailIntegration.class);

    public void sendRegisterCode(User user) {
        try{
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setTo(user.getEmail());
            simpleMailMessage.setFrom("1872556340@qq.com");
            simpleMailMessage.setSubject("用户激活验证");
            Date date = TimeCalculateUtil.calculateNewDate(new Date());
            String dateStr = TimeConvertUtil.format(date);
            String registerCode = buildRegisterCode();
            simpleMailMessage.setText(String.format("您好%s，您的验证码是%s，请在%s前完成验证。", user.getName(), registerCode, dateStr));
            javaMailSender.send(simpleMailMessage);
            registerCodeRepository.saveRegisterCode(user.getName(), registerCode);
        } catch(Exception e) {
            logger.error(String.format("给用户%s发送激活账户验证码邮件失败", user.getName()));
            throw new EmailFailedException("发送激活账户验证码邮件失败");
        }
    }

    private String buildRegisterCode() {
        StringBuilder registerCode = new StringBuilder();
        Random r = new Random();
        for(int i = 0; i < 6; i++) {
            int code = r.nextInt(10);
            registerCode.append(code);
        }
        return registerCode.toString();
    }

    public void sendRegisterSuccessEmail(User user) {
        try{
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setTo(user.getEmail());
            simpleMailMessage.setFrom("1872556340@qq.com");
            simpleMailMessage.setSubject("用户注册账户成功");
            simpleMailMessage.setText(String.format("您好%s，您已注册成功。", user.getName()));
            javaMailSender.send(simpleMailMessage);
        } catch(Exception e) {
            logger.error(String.format("给用户%s发送注册成功邮件失败", user.getName()));
            throw new EmailFailedException("发送注册成功邮件失败");
        }
    }

    public void sendMusicRecommendationEmail(int userId, String musicName) {
        User user = userMapper.queryById(userId);
        try{
            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
            simpleMailMessage.setTo(user.getEmail());
            simpleMailMessage.setFrom("1872556340@qq.com");
            simpleMailMessage.setSubject("音乐推荐");
            simpleMailMessage.setText(String.format("您好%s，您关注的%s已更新。", user.getName(), musicName));
            javaMailSender.send(simpleMailMessage);
        } catch(Exception e) {
            logger.error(String.format("给用户%s发送音乐推荐邮件失败", user.getName()));
            throw new EmailFailedException("发送音乐推荐邮件失败");
        }
    }
}
