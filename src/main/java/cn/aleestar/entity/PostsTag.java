package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName(value = "aleestar_posts_tag")
public class PostsTag {

    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    //文章id
    private String postsId;
    //标签id
    private String tagId;
}
