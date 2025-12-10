package com.reward_project.music.controller;

import com.reward_project.music.controller.cmd.UserLoginCmd;
import com.reward_project.music.controller.cmd.UserRegisterCmd;
import com.reward_project.music.controller.vo.BaseVO;
import com.reward_project.music.exception.*;
import com.reward_project.music.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public BaseVO register(@RequestBody UserRegisterCmd userRegisterCmd) {
        long start = System.currentTimeMillis();
        long end;
        try {
            userService.register(userRegisterCmd);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (UserExistentException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(501, end - start, false, e.getMessage());
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "用户注册失败，未知异常");
        }
    }

    @PostMapping("/activate")
    public BaseVO activate(int userId, String registerCode) {
        long start = System.currentTimeMillis();
        long end;
        try {
            userService.activate(userId, registerCode);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (RegisterCodeInvalidException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(501, end - start, false, e.getMessage());
        } catch (RepeatActivateException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(502, end - start, false, e.getMessage());
        } catch (RegisterCodeErrorException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(503, end - start, false, e.getMessage());
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "用户注册失败，未知异常");
        }
    }

    @PostMapping("/resend")
    public BaseVO resendRegisterCode(int userId) {
        long start = System.currentTimeMillis();
        long end;
        try {
            userService.resendRegisterCode(userId);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "重新发送验证码失败");
        }
    }

    @GetMapping("/login")
    public BaseVO login(@RequestBody UserLoginCmd userLoginCmd) {
        long start = System.currentTimeMillis();
        long end;
        try {
            userService.login(userLoginCmd);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (UserNotExistException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(501, end - start, false, e.getMessage());
        } catch (UserStatusErrorException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(502, end - start, false, e.getMessage());
        } catch (UserPasswordErrorException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(503, end - start, false, e.getMessage());
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "用户登录，未知异常");
        }
    }

//    @PostMapping("/add/tags")
//    public BaseVO addTags(String userName, String... tags) {
//        long start = System.currentTimeMillis();
//        long end;
//        try {
//            userService.addTags(userName, tags);
//            end = System.currentTimeMillis();
//            return BaseVO.buildBaseVo(200, end - start, true, null);
//        } catch (UserNotLoginException e) {
//            end = System.currentTimeMillis();
//            return BaseVO.buildBaseVo(501, end - start, false, e.getMessage());
//        } catch (Exception e) {
//            end = System.currentTimeMillis();
//            return BaseVO.buildBaseVo(500, end - start, false, "用户添加兴趣标签，未知异常");
//        }
//    }

    @PostMapping("/update/tags")
    public BaseVO updateTags(String userName, String... tags) {
        long start = System.currentTimeMillis();
        long end;
        try {
            userService.updateTags(userName, tags);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "用户更新兴趣标签，未知异常");
        }
    }
}
