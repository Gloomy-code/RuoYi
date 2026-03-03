package com.ruoyi.controller;

import com.ruoyi.annotation.Log;
import com.ruoyi.common.PageQuery;
import com.ruoyi.common.PageResult;
import com.ruoyi.common.Result;
import com.ruoyi.domain.SysRole;
import com.ruoyi.enums.BusinessType;
import com.ruoyi.service.SysRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色管理控制器
 *
 * @author ruoyi
 */
@Tag(name = "角色管理")
@RestController
@RequestMapping("/system/role")
public class SysRoleController {

    @Autowired
    private SysRoleService roleService;

    /**
     * 获取角色列表
     */
    @Operation(summary = "获取角色列表")
    @PreAuthorize("hasAuthority('system:role:list')")
    @GetMapping("/list")
    public PageResult<SysRole> list(SysRole role, PageQuery pageQuery) {
        return roleService.selectRolePage(role, pageQuery);
    }

    /**
     * 获取所有角色
     */
    @Operation(summary = "获取所有角色")
    @GetMapping("/all")
    public Result<List<SysRole>> all() {
        return Result.success(roleService.selectRoleAll());
    }

    /**
     * 根据角色ID获取详细信息
     */
    @Operation(summary = "获取角色详情")
    @PreAuthorize("hasAuthority('system:role:query')")
    @GetMapping("/{roleId}")
    public Result<SysRole> getInfo(@PathVariable Long roleId) {
        return Result.success(roleService.getById(roleId));
    }

    /**
     * 新增角色
     */
    @Operation(summary = "新增角色")
    @PreAuthorize("hasAuthority('system:role:add')")
    @Log(title = "角色管理", businessType = BusinessType.INSERT)
    @PostMapping
    public Result<Void> add(@Valid @RequestBody SysRole role) {
        roleService.save(role);
        return Result.success();
    }

    /**
     * 修改角色
     */
    @Operation(summary = "修改角色")
    @PreAuthorize("hasAuthority('system:role:edit')")
    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public Result<Void> edit(@Valid @RequestBody SysRole role) {
        roleService.updateById(role);
        return Result.success();
    }

    /**
     * 删除角色
     */
    @Operation(summary = "删除角色")
    @PreAuthorize("hasAuthority('system:role:remove')")
    @Log(title = "角色管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{roleIds}")
    public Result<Void> remove(@PathVariable List<Long> roleIds) {
        roleService.removeByIds(roleIds);
        return Result.success();
    }

    /**
     * 修改角色状态
     */
    @Operation(summary = "修改角色状态")
    @PreAuthorize("hasAuthority('system:role:edit')")
    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public Result<Void> changeStatus(@RequestBody SysRole role) {
        SysRole updateRole = new SysRole();
        updateRole.setRoleId(role.getRoleId());
        updateRole.setStatus(role.getStatus());
        roleService.updateById(updateRole);
        return Result.success();
    }
}
