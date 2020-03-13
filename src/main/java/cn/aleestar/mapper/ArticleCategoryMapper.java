package cn.aleestar.mapper;

import cn.aleestar.entity.ArticleCategory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ArticleCategoryMapper extends BaseMapper<ArticleCategory> {

    @Select("SELECT * FROM x_article_category WHERE article_id = #{articleId}")
    ArticleCategory findByArticleId(Integer articleId);

    @Delete("DELETE FROM x_article_category WHERE article_id = #{articleId}")
    void deleteByArticleId(Integer articleId);
}
