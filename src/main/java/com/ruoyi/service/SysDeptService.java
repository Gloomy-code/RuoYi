package com.ruoyi.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.domain.SysDept;
import com.ruoyi.mapper.SysDeptMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 部门服务实现
 *
 * @author ruoyi
 */
@Service
public class SysDeptService extends ServiceImpl<SysDeptMapper, SysDept> {

    /**
     * 查询部门列表
     */
    public List<SysDept> selectDeptList(SysDept dept) {
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(dept.getParentId() != null, SysDept::getParentId, dept.getParentId())
               .like(StringUtils.isNotBlank(dept.getDeptName()), SysDept::getDeptName, dept.getDeptName())
               .eq(StringUtils.isNotBlank(dept.getStatus()), SysDept::getStatus, dept.getStatus())
               .orderByAsc(SysDept::getParentId)
               .orderByAsc(SysDept::getOrderNum);
        return list(wrapper);
    }

    /**
     * 查询部门树
     */
    public List<SysDept> selectDeptTree() {
        List<SysDept> depts = list(new LambdaQueryWrapper<SysDept>()
                .eq(SysDept::getStatus, "0")
                .orderByAsc(SysDept::getParentId)
                .orderByAsc(SysDept::getOrderNum));
        return buildDeptTree(depts);
    }

    /**
     * 构建部门树
     */
    private List<SysDept> buildDeptTree(List<SysDept> depts) {
        List<SysDept> returnList = new ArrayList<>();
        List<Long> deptIds = depts.stream().map(SysDept::getDeptId).collect(Collectors.toList());
        
        for (SysDept dept : depts) {
            if (!deptIds.contains(dept.getParentId())) {
                recursionFn(depts, dept);
                returnList.add(dept);
            }
        }
        
        if (returnList.isEmpty()) {
            returnList = depts;
        }
        return returnList;
    }

    private void recursionFn(List<SysDept> list, SysDept dept) {
        List<SysDept> childList = getChildList(list, dept);
        dept.setChildren(childList);
        for (SysDept child : childList) {
            if (hasChild(list, child)) {
                recursionFn(list, child);
            }
        }
    }

    private List<SysDept> getChildList(List<SysDept> list, SysDept dept) {
        return list.stream()
                .filter(d -> d.getParentId().equals(dept.getDeptId()))
                .collect(Collectors.toList());
    }

    private boolean hasChild(List<SysDept> list, SysDept dept) {
        return getChildList(list, dept).size() > 0;
    }
}
