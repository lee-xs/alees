package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "aleestar_role_permission")
public class RolePermission {

    //角色ID
    private String roleId;
    //权限ID
    private String permissionId;

}
