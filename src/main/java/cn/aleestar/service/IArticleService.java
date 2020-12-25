package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Article;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface IArticleService {

    /**
     * 添加文章
     * @param article
     * @return
     */
    Response save(Article article);

    /**
     * 根据id删除文章
     * @param ids
     * @return
     */
    Response delete(Integer... ids);

    /**
     * 更新文章的信息
     * @param article
     * @return
     */
    Response update(Article article);

    /**
     * 增加文章访问记录
     * @param articleId
     * @param articleTitle
     * @param ipAddress
     * @return
     */
    Response addViews(Integer articleId, String articleTitle, String ipAddress);

    /**
     * 更新喜欢量
     * @param articleId
     * @param ipAddress
     */
    Response addLikes(Integer articleId, String ipAddress);

    /**
     * 更新评论量
     * @param id
     */
    void updateComments(Integer id);

    /**
     * 查询文章详情
     * @param articleId
     * @return
     */
    Response findArticle(Integer articleId);

    /**
     * 分页查询文章数据
     * @param pageCode
     * @param pageSize
     * @return
     */
    Page<Article> page(Integer pageCode, Integer pageSize);

    /**
     * 查看文章数量
     * @return
     */
    Integer findCount();

    /**
     * 根据分类id查询文章列表
     * @param pageCode
     * @param pageSize
     * @param name
     * @return
     */
    Page<Article> findPageByCategory(Integer pageCode, Integer pageSize, String name);

    /**
     * 根据标签id查询文章列表
     * @param pageCode
     * @param pageSize
     * @param tagName
     * @return
     */
    Page<Article> findPageByTag(Integer pageCode, Integer pageSize, String tagName);

    /**
     * 查询热门文章
     * @return
     */
    List<Article> findHot();

    /**
     * 随机五章文章
     * @return
     */
    List<Article> findRand();

    /**
     * 归档
     * @return
     */
    List<JSONObject> findArchives();

    /**
     * 查询草稿箱
     * @param pageCode
     * @param pageSize
     * @return
     */
    Page<Article> findDrafts(Integer pageCode, Integer pageSize);

    /**
     * 查询回收站
     * @param pageCode
     * @param pageSize
     * @return
     */
    Page<Article> findRecycle(Integer pageCode, Integer pageSize);

    /**
     * 移送至回收站
     * @param id
     * @return
     */
    Response moveRecycle(Integer id);

    /**
     * 查询文章喜欢总数
     * @param id
     * @return
     */
    Response findLikesCount(Integer id);

    /**
     * 文章搜索
     * @param pageCode
     * @param pageSize
     * @param search
     * @return
     */
    Page<Article> findSearch(Integer pageCode, Integer pageSize, String search);

    /**
     * 评论量
     * @return
     */
    Integer findCommentsCount();
}
