package cn.aleestar.mapper;

import cn.aleestar.entity.PostsTag;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PostsTagMapper extends BaseMapper<PostsTag> {

    @Select("SELECT * FROM x_article_tag WHERE article_id = #{articleId}")
    List<PostsTag> findByArticleId(String articleId);

    @Delete("DELETE FROM x_article_tag WHERE article_id = #{articleId}")
    void deleteByArticleId(String articleId);

    @Select("SELECT * FROM x_article_tag WHERE tag_id = #{tagId} ORDER BY id DESC")
    List<PostsTag> findByTagId(Integer tagId);
}
