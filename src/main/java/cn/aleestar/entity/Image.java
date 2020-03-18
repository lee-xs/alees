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
@TableName(value = "x_image")
public class Image implements Serializable {

    private static final long serialVersionUID = -5072569616992634593L;

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 图片key
     */
    private String path;

    /**
     * 图片url
     */
    private String url;

    /**
     * 存储方式标识
     */
    private String sign;

    /**
     * 上传日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date uploadTime;

}
