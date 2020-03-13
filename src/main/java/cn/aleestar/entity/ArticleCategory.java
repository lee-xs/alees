package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName(value = "x_article_category")
public class ArticleCategory {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private Integer articleId;

    private Integer categoryId;

}
