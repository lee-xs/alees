package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.models.auth.In;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName(value = "x_links")
public class Links implements Serializable {

    private static final long serialVersionUID = -7139829050574159796L;

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 网站名称
     */
    private String name;

    /**
     * 网站地址
     */
    private String url;

    /**
     * 网站logo
     */
    private String logo;

    /**
     * 网站联系邮箱
     */
    private String email;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 加入时间
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date created;

    /**
     * 状态
     * 0 待审核
     * 1 正常显示
     * 2 取消 删除
     */
    private Integer state;

}
