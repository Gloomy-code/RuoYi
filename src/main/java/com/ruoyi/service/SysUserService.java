package com.ruoyi.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.PageQuery;
import com.ruoyi.common.PageResult;
import com.ruoyi.domain.SysUser;
import com.ruoyi.dto.UserDTO;
import com.ruoyi.mapper.SysUserMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户服务实现
 *
 * @author ruoyi
 */
@Service
public class SysUserService extends ServiceImpl<SysUserMapper, SysUser> {

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * 根据用户名查询用户
     */
    public SysUser selectUserByUserName(String userName) {
        return baseMapper.selectUserByUserName(userName);
    }

    /**
     * 分页查询用户列表
     */
    public PageResult<SysUser> selectUserPage(SysUser user, PageQuery pageQuery) {
        Page<SysUser> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(user.getUserName()), SysUser::getUserName, user.getUserName())
               .like(StringUtils.isNotBlank(user.getNickName()), SysUser::getNickName, user.getNickName())
               .like(StringUtils.isNotBlank(user.getPhonenumber()), SysUser::getPhonenumber, user.getPhonenumber())
               .eq(StringUtils.isNotBlank(user.getStatus()), SysUser::getStatus, user.getStatus())
               .eq(user.getDeptId() != null, SysUser::getDeptId, user.getDeptId())
               .orderByDesc(SysUser::getCreateTime);
        
        Page<SysUser> result = page(page, wrapper);
        return PageResult.build(result);
    }

    /**
     * 新增用户
     */
    @Transactional
    public boolean insertUser(UserDTO userDTO) {
        SysUser user = new SysUser();
        BeanUtils.copyProperties(userDTO, user);
        
        // 加密密码
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        
        return save(user);
    }

    /**
     * 修改用户
     */
    @Transactional
    public boolean updateUser(UserDTO userDTO) {
        SysUser user = new SysUser();
        BeanUtils.copyProperties(userDTO, user);
        
        // 如果密码不为空，则加密
        if (StringUtils.isNotBlank(userDTO.getPassword())) {
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        } else {
            user.setPassword(null);
        }
        
        return updateById(user);
    }

    /**
     * 重置用户密码
     */
    public boolean resetPassword(Long userId, String password) {
        SysUser user = new SysUser();
        user.setUserId(userId);
        user.setPassword(passwordEncoder.encode(password));
        return updateById(user);
    }

    /**
     * 校验用户名是否唯一
     */
    public boolean checkUserNameUnique(String userName) {
        return count(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUserName, userName)) == 0;
    }
}
