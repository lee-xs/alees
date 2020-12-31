package cn.aleestar.service.impl;

import cn.aleestar.entity.Permission;
import cn.aleestar.entity.RolePermission;
import cn.aleestar.mapper.PermissionMapper;
import cn.aleestar.service.IPermissionService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PermissionService extends ServiceImpl<PermissionMapper, Permission> implements IPermissionService {

    @Autowired
    private PermissionMapper permissionMapper;
    @Autowired
    private RolePermissionService rolePermissionService;

    @Override
    public List<Permission> findPermissionList(String roleId) {
        List<Permission> permissionList = new ArrayList<>();
        QueryWrapper<RolePermission> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role_id", roleId);
        List<RolePermission> rolePermissionList = rolePermissionService.list(queryWrapper);
        rolePermissionList.forEach(rolePermission -> {
            Permission permission = permissionMapper.selectOne(new LambdaQueryWrapper<Permission>().eq(Permission::getId, rolePermission.getPermissionId()));
            permissionList.add(permission);
        });
        return permissionList;
    }

}
