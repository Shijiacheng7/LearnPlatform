package com.learnplatform.controller;

import com.learnplatform.entity.SysUser;
import com.learnplatform.service.SysUserService;
import com.learnplatform.util.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private SysUserService userService;

    @PostMapping("/login")
    public ResultUtil login(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam Integer role) {
        SysUser user = userService.login(username, password, role);
        if (user != null) {
            return ResultUtil.success().data("userInfo", user);
        } else {
            return ResultUtil.error().msg("用户名/密码/角色错误");
        }
    }
}
