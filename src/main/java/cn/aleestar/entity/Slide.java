package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;


@Data
@TableName("x_slide")
public class Slide implements Serializable {

    private static final long serialVersionUID = -4873253656150149044L;
    /**
     * 编号 自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 幻灯片名称
     */
    private String title;

    /**
     * 幻灯片链接
     */
    private String url;

    /**
     * 文章id
     */
    private Integer articleId;

    /**
     * 幻灯片图片地址
     */
    private String cover;

    /**
     * 排序编号
     */
    private Integer sort = 1;


}
