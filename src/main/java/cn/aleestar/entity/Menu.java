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
@TableName(value = "x_admin")
public class Menu implements Serializable {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String name;

    private String title;

    private Integer weight;

    private Integer state;
}
