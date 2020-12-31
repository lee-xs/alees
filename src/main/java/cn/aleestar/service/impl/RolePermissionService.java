package cn.aleestar.service.impl;

import cn.aleestar.entity.RolePermission;
import cn.aleestar.mapper.RolePermissionMapper;
import cn.aleestar.service.IRolePermissionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class RolePermissionService extends ServiceImpl<RolePermissionMapper, RolePermission> implements IRolePermissionService {
}
