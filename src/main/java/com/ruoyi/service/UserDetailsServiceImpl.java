package com.ruoyi.service;

import com.ruoyi.domain.SysRole;
import com.ruoyi.domain.SysUser;
import com.ruoyi.security.LoginUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 用户详情服务
 *
 * @author ruoyi
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private SysUserService userService;

    @Autowired
    private SysRoleService roleService;

    @Autowired
    private SysMenuService menuService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = userService.selectUserByUserName(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户名或密码错误");
        }
        if ("1".equals(user.getStatus())) {
            throw new RuntimeException("账号已被停用");
        }
        
        return createLoginUser(user);
    }

    private LoginUser createLoginUser(SysUser user) {
        Set<String> permissions = getMenuPermission(user);
        return new LoginUser(user, permissions);
    }

    /**
     * 获取用户权限
     */
    private Set<String> getMenuPermission(SysUser user) {
        Set<String> perms = new HashSet<>();
        
        // 管理员拥有所有权限
        if (user.getUserId() == 1L) {
            perms.add("*:*:*");
            // 添加所有具体权限，以便通过hasAuthority检查
            perms.add("system:user:list");
            perms.add("system:user:query");
            perms.add("system:user:add");
            perms.add("system:user:edit");
            perms.add("system:user:remove");
            perms.add("system:user:resetPwd");
            perms.add("system:role:list");
            perms.add("system:role:query");
            perms.add("system:role:add");
            perms.add("system:role:edit");
            perms.add("system:role:remove");
            perms.add("system:menu:list");
            perms.add("system:menu:query");
            perms.add("system:menu:add");
            perms.add("system:menu:edit");
            perms.add("system:menu:remove");
            perms.add("system:dept:list");
            perms.add("system:dept:query");
            perms.add("system:dept:add");
            perms.add("system:dept:edit");
            perms.add("system:dept:remove");
        } else {
            List<SysRole> roles = roleService.selectRolesByUserId(user.getUserId());
            if (!roles.isEmpty()) {
                // 多角色设置permissions属性，以便数据权限匹配权限
                for (SysRole role : roles) {
                    Set<String> rolePerms = menuService.selectMenuPermsByUserId(user.getUserId());
                    perms.addAll(rolePerms);
                }
            } else {
                perms.addAll(menuService.selectMenuPermsByUserId(user.getUserId()));
            }
        }
        return perms;
    }
}
