package com.learnplatform.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.learnplatform.entity.SysUser;

public interface SysUserService extends IService<SysUser> {
    SysUser login(String username, String password, Integer role);
}
