package cn.alees.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName(value = "x_options")
public class Options implements Serializable {

    @TableId
    private Integer id = 1;


    /**
     * 系统上传图片模式
     *
     * 默认七牛
     */
    private String uploadMode = "qiniu";








}
