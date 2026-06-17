package com.example.grademanagement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.grademanagement.entity.SysUser;

public interface SysUserService extends IService<SysUser> {
    /**
     * 用户登录
     * @param username 账号
     * @param password 密码
     * @return 登录成功返回用户信息，失败返回null
     */
    SysUser login(String username, String password);
}