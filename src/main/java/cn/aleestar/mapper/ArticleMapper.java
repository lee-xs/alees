package cn.aleestar.mapper;

import cn.aleestar.entity.Article;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    @Select("SELECT id FROM x_article ORDER BY id DESC LIMIT 1")
    Integer findLastId();

    @Update("UPDATE x_article SET views = (views + 1) WHERE id = #{id}")
    void addViews(Integer id);

    @Update("UPDATE x_article SET likes = (likes + 1) WHERE id = #{id}")
    void addLikes(Integer id);

    @Update("UPDATE x_article SET comments = (comments + 1) WHERE id = #{id}")
    void updateComments(Integer id);

    List<Article> findPageByState(Integer state, Page<Article> page);

    @Select("SELECT COUNT(*) FROM x_article WHERE state = 1")
    Integer findCount();

    /**
     * 根据标签查询文章分页
     * @param name
     * @param page
     * @return
     */
    List<Article> findPageByCategory(String name, Page<Article> page);

    /**
     * 根据分类查询文章分页
     * @param tagName
     * @param page
     * @return
     */
    List<Article> findPageByTag(String tagName, Page<Article> page);

    /**
     * 查询热门文章
     * @return
     */
    @Select("SELECT * FROM x_article WHERE state = 1 ORDER BY views DESC, likes DESC, publish_time DESC, comments DESC LIMIT 5")
    List<Article> findHot();

    /**
     * 查询所有文章
     * @return
     */
    @Select("SELECT * FROM x_article WHERE state = 1")
    List<Article> findAll();

    /**
     * 按年月查询所有日期
     * @return
     */
    @Select("SELECT DISTINCT DATE_FORMAT(publish_time,'%Y-%m') FROM x_article ORDER BY DATE_FORMAT(publish_time,'%Y-%m') DESC")
    List<String> findDateList();

    /**
     * 按年月查询文章列表
     * @param time
     * @return
     */
    @Select("SELECT * FROM x_article WHERE state = 1 AND publish_time LIKE CONCAT('%',#{time},'%') ORDER BY publish_time DESC")
    List<Article> findByDate(String time);

    /**
     * 查询草稿箱
     * @param page
     * @return
     */
    @Select("SELECT * FROM x_article WHERE state = 2 ORDER BY create_time DESC")
    List<Article> findDrafts(Page<Article> page);

    /**
     * 查询回收站
     * @param page
     * @return
     */
    @Select("SELECT * FROM x_article WHERE state = 0 ORDER BY edit_time DESC")
    List<Article> findRecycle(Page<Article> page);

    /**
     * 移送至回收站
     * @param id
     */
    @Update("UPDATE x_article SET state = 0 WHERE id = #{id}")
    void moveRecycle(Integer id);

    /**
     * 查询文章的上一篇文章
     * @param articleId
     * @return
     */
    @Select("SELECT id, title, publish_time FROM x_article WHERE state = 1 AND id < #{articleId} ORDER BY id DESC limit 1")
    Article findPrevious(Integer articleId);

    /**
     * 查询当前文章的下一篇文章
     * @param articleId
     * @return
     */
    @Select("SELECT id, title, publish_time FROM x_article WHERE state = 1 AND id > #{articleId} ORDER BY id limit 1")
    Article findNext(Integer articleId);

    /**
     * 搜索查询
     * @param search
     * @return
     */
    @Select("SELECT * FROM x_article WHERE state = 1 AND (title LIKE concat('%', #{search},'%') OR content LIKE concat('%', #{search},'%')) ORDER BY publish_time DESC")
    List<Article> findSearch(String search, Page<Article> page);

    @Select("SELECT SUM(comments) FROM x_articl` where state = 1")
    Integer findCommentsCount();
}
