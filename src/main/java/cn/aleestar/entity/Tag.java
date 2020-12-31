package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "aleestar_tag")
public class Tag implements Serializable {

    private static final long serialVersionUID = -7799672999732690847L;

    //主键
    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    //标签名称
    private String name;
    //数量
    private Integer count;

}
