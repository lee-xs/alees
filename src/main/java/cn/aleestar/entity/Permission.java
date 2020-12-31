package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@TableName(value = "aleestar_permission")
public class Permission {

    //主键
    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    //父级ID
    private String parentId;
    //权限名称
    private String name;
    //权限编码
    private String code;
    //权限类型（menu button）
    private String type;
    //菜单url
    private String url;
    //描述
    private String description;
    //创建时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String createTime;
}
