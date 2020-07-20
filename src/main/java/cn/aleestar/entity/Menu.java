package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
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
@TableName(value = "x_menu")
public class Menu implements Serializable {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 站点目录索引
     */
    private String indexes;

    /**
     * 外部url连接
     */
    private String url;

    /**
     * 标题
     */
    private String title;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态
     */
    private Integer state;
}
