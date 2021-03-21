package cn.alees.service.impl;

import cn.alees.entity.RolePermission;
import cn.alees.mapper.RolePermissionMapper;
import cn.alees.service.IRolePermissionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class RolePermissionService extends ServiceImpl<RolePermissionMapper, RolePermission> implements IRolePermissionService {
}
