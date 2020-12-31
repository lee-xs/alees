package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName(value = "aleestar_site")
public class Site implements Serializable {

    private static final long serialVersionUID = -556281699718669191L;

    @TableId
    private String id = "540972728883085321";
    //网站名称
    private String siteName;
    //网站地址
    private String siteUrl;
    //站长 拥有者
    private String owner;
    //备案号
    private String icp;
    //logo
    private String logo;
    //概况图
    private String face;
    //关于
    private String about;
    //qq
    private String qq;
    //qq二维码
    private String qqCode;
    //微信二维码
    private String wechatCode;
    //公众号二维码
    private String wechatOaCode;
    //微信名
    private String wechatName;
    //微信号码
    private String wechatMark;
    //小程序二维码
    private String mpCode;
    //github地址
    private String github;
    //gitee码云地址
    private String gitee;
    //运行时间
    @DateTimeFormat(pattern = "yyyy-MM-dd hh:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd hh:mm:ss", timezone = "GMT+8")
    private Date run;
    //文章数量
    @TableField(exist = false)
    private Integer postsNum;
    //留言数量
    @TableField(exist = false)
    private Integer leaveWords;
    //管理员信息
    @TableField(exist = false)
    private User user;

}
