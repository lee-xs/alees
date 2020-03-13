package cn.aleestar.service.impl;

import cn.aleestar.entity.*;
import cn.aleestar.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

/**
 * Spring Cacheable标签 内部调用处理类
 */
@Service
public class CacheService {

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private ArticleCategoryMapper articleCategoryMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private ArticleTagMapper articleTagMapper;

    @Autowired
    private TagMapper tagMapper;

    @Autowired
    private ArticleService articleService;

    /**
     * 查询文章详情 并存入缓存
     * @param id
     * @return
     */
    @Cacheable(value = "article", key = "'article_id_' + #id")
    public Article findById(Integer id) {
        Article article = articleMapper.selectById(id);
        articleService.findCategoryTag(article);
        return article;
    }




}
