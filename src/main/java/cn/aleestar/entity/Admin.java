package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@TableName(value = "x_admin")
public class Admin implements Serializable {

    private static final long serialVersionUID = 7414039037092683562L;

    //ID
    private Integer id;
    //用户名
    private String username;
    //昵称
    private String nickname;
    //密码
    private String password;
    //盐值
    private String salt;
    //邮箱
    private String email;
    //头像
    private String avatar;

}
