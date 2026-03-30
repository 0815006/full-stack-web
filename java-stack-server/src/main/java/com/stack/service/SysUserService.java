package com.stack.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.stack.entity.SysUser;

/**
 * 用户服务接口
 */
public interface SysUserService extends IService<SysUser> {
    
    /**
     * 用户登录逻辑
     * @param username 用户名
     * @param password 密码
     * @return 登录成功的 Token
     */
    String login(String username, String password);
}
