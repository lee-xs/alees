package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
@Accessors(chain = true)
@TableName(value = "aleestar_user")
public class User implements Serializable {

    //主键ID
    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    //用户名,昵称
    private String username;
    //盐值
    private String salt;
    //密码
    private String password;
    //邮箱
    private String email;
    //ip地址
    private String ip;
    //头像
    private String avatar;
    //上次访问时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastVisitTime;
    //本次访问时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date visitTime;
    //状态
    private String status;
    //角色id
    private String roleId;

}
