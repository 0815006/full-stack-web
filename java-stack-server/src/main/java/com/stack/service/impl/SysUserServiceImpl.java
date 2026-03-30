package com.stack.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.stack.common.utils.SecurityUtils;
import com.stack.entity.SysUser;
import com.stack.mapper.SysUserMapper;
import com.stack.service.SysUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户服务实现类
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String login(String username, String password) {
        // 1. 查询用户
        SysUser user = this.getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, username));

        // 2. 校验密码
        if (user == null || !SecurityUtils.matchesPassword(password, user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 3. 更新登录次数 (原子自增)
        user.setLoginCount(user.getLoginCount() + 1);
        this.updateById(user);

        // 4. 执行登录并返回 Token
        StpUtil.login(user.getId());
        return StpUtil.getTokenValue();
    }
}
