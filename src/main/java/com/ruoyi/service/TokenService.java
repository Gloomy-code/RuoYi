package com.ruoyi.service;

import cn.hutool.core.util.IdUtil;
import com.ruoyi.security.JwtTokenUtil;
import com.ruoyi.security.LoginUser;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Token服务（使用内存缓存，无需Redis）
 *
 * @author ruoyi
 */
@Service
public class TokenService {

    private static final Logger log = LoggerFactory.getLogger(TokenService.class);
    private static final Long MILLIS_MINUTE_TEN = 20 * 60 * 1000L;

    // 使用内存缓存存储登录用户
    private static final Map<String, LoginUser> TOKEN_CACHE = new ConcurrentHashMap<>();

    @Value("${jwt.expiration}")
    private Long expiration;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    /**
     * 创建Token
     */
    public String createToken(LoginUser loginUser) {
        String token = IdUtil.fastUUID();
        loginUser.setToken(token);
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(loginUser.getLoginTime() + expiration);
        
        // 缓存登录用户信息到内存
        TOKEN_CACHE.put(token, loginUser);
        log.info("创建Token成功, userKey: {}, 缓存大小: {}", token, TOKEN_CACHE.size());
        
        return jwtTokenUtil.createToken(loginUser);
    }

    /**
     * 从请求中获取登录用户
     */
    public LoginUser getLoginUser(HttpServletRequest request) {
        String token = jwtTokenUtil.getToken(request);
        log.info("解析请求token: {}", token != null ? token.substring(0, Math.min(20, token.length())) + "..." : "null");
        
        if (StringUtils.isNotBlank(token)) {
            String userKey = jwtTokenUtil.getUserKey(token);
            log.info("解析出的userKey: {}", userKey);
            
            if (StringUtils.isNotBlank(userKey)) {
                LoginUser loginUser = TOKEN_CACHE.get(userKey);
                log.info("从缓存获取用户: {}, 当前缓存keys: {}", loginUser != null ? loginUser.getUsername() : "null", TOKEN_CACHE.keySet());
                
                // 检查是否过期
                if (loginUser != null && loginUser.getExpireTime() > System.currentTimeMillis()) {
                    return loginUser;
                } else if (loginUser != null) {
                    // 已过期，移除
                    TOKEN_CACHE.remove(userKey);
                    log.info("用户token已过期，已移除");
                }
            }
        }
        return null;
    }

    /**
     * 验证Token有效期，若即将过期则刷新
     */
    public void verifyToken(LoginUser loginUser) {
        Long expireTime = loginUser.getExpireTime();
        Long currentTime = System.currentTimeMillis();
        
        // 如果过期时间在20分钟内，则刷新Token
        if (expireTime - currentTime <= MILLIS_MINUTE_TEN) {
            refreshToken(loginUser);
        }
    }

    /**
     * 刷新Token
     */
    public void refreshToken(LoginUser loginUser) {
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(loginUser.getLoginTime() + expiration);
        TOKEN_CACHE.put(loginUser.getToken(), loginUser);
    }

    /**
     * 删除用户Token
     */
    public void deleteLoginUser(String token) {
        if (StringUtils.isNotBlank(token)) {
            TOKEN_CACHE.remove(token);
        }
    }
}
