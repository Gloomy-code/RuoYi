package com.ruoyi.controller;

import com.ruoyi.common.Result;
import com.ruoyi.domain.SysMenu;
import com.ruoyi.domain.SysUser;
import com.ruoyi.dto.LoginDTO;
import com.ruoyi.security.LoginUser;
import com.ruoyi.service.LoginService;
import com.ruoyi.service.SysMenuService;
import com.ruoyi.service.TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 登录控制器
 *
 * @author ruoyi
 */
@Tag(name = "登录认证")
@RestController
public class LoginController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private SysMenuService menuService;

    /**
     * 登录
     */
    @Operation(summary = "登录")
    @PostMapping("/login")
    public Result<Map<String, String>> login(@Valid @RequestBody LoginDTO loginDTO) {
        String token = loginService.login(loginDTO);
        Map<String, String> result = new HashMap<>();
        result.put("token", token);
        return Result.success(result);
    }

    /**
     * 获取用户信息
     */
    @Operation(summary = "获取用户信息")
    @GetMapping("/getInfo")
    public Result<Map<String, Object>> getInfo(HttpServletRequest request) {
        LoginUser loginUser = tokenService.getLoginUser(request);
        SysUser user = loginUser.getUser();
        Set<String> permissions = loginUser.getPermissions();
        
        Map<String, Object> result = new HashMap<>();
        result.put("user", user);
        result.put("permissions", permissions);
        result.put("roles", permissions);
        
        return Result.success(result);
    }

    /**
     * 获取路由信息
     */
    @Operation(summary = "获取路由菜单")
    @GetMapping("/getRouters")
    public Result<List<SysMenu>> getRouters(HttpServletRequest request) {
        LoginUser loginUser = tokenService.getLoginUser(request);
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(loginUser.getUserId());
        return Result.success(menus);
    }

    /**
     * 退出登录
     */
    @Operation(summary = "退出登录")
    @PostMapping("/logout")
    public Result<Void> logout(HttpServletRequest request) {
        try {
            LoginUser loginUser = tokenService.getLoginUser(request);
            if (loginUser != null) {
                tokenService.deleteLoginUser(loginUser.getToken());
            }
        } catch (Exception e) {
            // 忽略退出时的异常
        }
        return Result.success();
    }
}
