package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@TableName("aleestar_posts_classify")
public class PostsClassify {

    //主键
    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    //文章id
    private String postsId;
    //分类id
    private String classifyId;

}
