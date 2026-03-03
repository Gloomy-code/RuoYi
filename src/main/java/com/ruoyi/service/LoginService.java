package com.ruoyi.service;

import com.ruoyi.domain.SysLoginLog;
import com.ruoyi.dto.LoginDTO;
import com.ruoyi.mapper.SysLoginLogMapper;
import com.ruoyi.security.LoginUser;
import eu.bitwalker.useragentutils.UserAgent;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

/**
 * 登录服务
 *
 * @author ruoyi
 */
@Service
public class LoginService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private SysLoginLogMapper loginLogMapper;

    /**
     * 登录
     */
    public String login(LoginDTO loginDTO) {
        String username = loginDTO.getUsername();
        String password = loginDTO.getPassword();

        Authentication authentication;
        try {
            // 认证
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password));
        } catch (BadCredentialsException e) {
            recordLoginLog(username, "1", "用户名或密码错误");
            throw new RuntimeException("用户名或密码错误");
        } catch (Exception e) {
            recordLoginLog(username, "1", e.getMessage());
            throw new RuntimeException(e.getMessage());
        }

        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        
        // 记录登录信息
        recordLoginInfo(loginUser);
        recordLoginLog(username, "0", "登录成功");

        // 生成token
        return tokenService.createToken(loginUser);
    }

    /**
     * 记录登录信息
     */
    private void recordLoginInfo(LoginUser loginUser) {
        HttpServletRequest request = getRequest();
        UserAgent userAgent = UserAgent.parseUserAgentString(request.getHeader("User-Agent"));
        
        loginUser.setIpaddr(getIpAddr(request));
        loginUser.setBrowser(userAgent.getBrowser().getName());
        loginUser.setOs(userAgent.getOperatingSystem().getName());
    }

    /**
     * 记录登录日志
     */
    private void recordLoginLog(String username, String status, String msg) {
        try {
            HttpServletRequest request = getRequest();
            UserAgent userAgent = UserAgent.parseUserAgentString(request.getHeader("User-Agent"));
            
            SysLoginLog loginLog = new SysLoginLog();
            loginLog.setUserName(username);
            loginLog.setIpaddr(getIpAddr(request));
            loginLog.setBrowser(userAgent.getBrowser().getName());
            loginLog.setOs(userAgent.getOperatingSystem().getName());
            loginLog.setStatus(status);
            loginLog.setMsg(msg);
            loginLog.setLoginTime(LocalDateTime.now());
            
            loginLogMapper.insert(loginLog);
        } catch (Exception e) {
            // 忽略日志记录异常
        }
    }

    private HttpServletRequest getRequest() {
        return ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
    }

    private String getIpAddr(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return "0:0:0:0:0:0:0:1".equals(ip) ? "127.0.0.1" : ip;
    }
}
