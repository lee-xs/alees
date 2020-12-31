package cn.aleestar.service;

import cn.aleestar.entity.Permission;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface IPermissionService extends IService<Permission> {

    /**
     * 查询角色所有的权限
     * @param roleId
     * @return
     */
    List<Permission> findPermissionList(String roleId);
}
