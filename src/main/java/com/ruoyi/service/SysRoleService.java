package com.ruoyi.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.PageQuery;
import com.ruoyi.common.PageResult;
import com.ruoyi.domain.SysRole;
import com.ruoyi.mapper.SysRoleMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 角色服务实现
 *
 * @author ruoyi
 */
@Service
public class SysRoleService extends ServiceImpl<SysRoleMapper, SysRole> {

    /**
     * 根据用户ID查询角色列表
     */
    public List<SysRole> selectRolesByUserId(Long userId) {
        return baseMapper.selectRolesByUserId(userId);
    }

    /**
     * 分页查询角色列表
     */
    public PageResult<SysRole> selectRolePage(SysRole role, PageQuery pageQuery) {
        Page<SysRole> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        
        LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(role.getRoleName()), SysRole::getRoleName, role.getRoleName())
               .like(StringUtils.isNotBlank(role.getRoleKey()), SysRole::getRoleKey, role.getRoleKey())
               .eq(StringUtils.isNotBlank(role.getStatus()), SysRole::getStatus, role.getStatus())
               .orderByAsc(SysRole::getRoleSort);
        
        Page<SysRole> result = page(page, wrapper);
        return PageResult.build(result);
    }

    /**
     * 查询所有角色
     */
    public List<SysRole> selectRoleAll() {
        return list(new LambdaQueryWrapper<SysRole>()
                .eq(SysRole::getStatus, "0")
                .orderByAsc(SysRole::getRoleSort));
    }
}
