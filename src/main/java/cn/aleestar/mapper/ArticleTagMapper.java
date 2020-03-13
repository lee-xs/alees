package cn.aleestar.mapper;

import cn.aleestar.entity.ArticleTag;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleTagMapper extends BaseMapper<ArticleTag> {

    @Select("SELECT * FROM x_article_tag WHERE article_id = #{articleId}")
    List<ArticleTag> findByArticleId(Integer articleId);

    @Delete("DELETE FROM x_article_tag WHERE article_id = #{articleId}")
    void deleteByArticleId(Integer articleId);

    @Select("SELECT * FROM x_article_tag WHERE tag_id = #{tagId} ORDER BY id DESC")
    List<ArticleTag> findByTagId(Integer tagId);
}
