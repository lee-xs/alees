package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName(value = "x_tag")
public class Tag implements Serializable {

    private static final long serialVersionUID = -7799672999732690847L;

    /**
     * 标签编号
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 标签名称
     */
    private String name;


    /**
     * 数量
     */
    private Integer count;

}
