package com.stack.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.stack.common.result.Result;
import com.stack.common.utils.SecurityUtils;
import com.stack.entity.SysUser;
import com.stack.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final SysUserService userService;

    /**
     * 登录接口
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginDTO loginDTO) {
        String token = userService.login(loginDTO.username(), loginDTO.password());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        return Result.success("登录成功", data);
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/info")
    public Result<UserInfoVO> getInfo() {
        long userId = StpUtil.getLoginIdAsLong();
        SysUser user = userService.getById(userId);
        
        String phone = "未设置";
        if (user.getPhone() != null) {
            try {
                phone = SecurityUtils.decryptAES(user.getPhone());
            } catch (Exception e) {
                phone = user.getPhone();
            }
        }
        
        return Result.success(new UserInfoVO(user.getUsername(), phone, user.getLoginCount()));
    }

    /**
     * 登出接口
     */
    @PostMapping("/logout")
    public Result<Void> logout() {
        StpUtil.logout();
        return Result.success("登出成功", null);
    }

    /**
     * 登录参数 Record
     */
    public record LoginDTO(String username, String password) {}

    /**
     * 用户信息响应 Record
     */
    public record UserInfoVO(String username, String phone, Integer loginCount) {}
}
