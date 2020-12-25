package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.*;
import cn.aleestar.enums.ArticleStateEnum;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.intefaces.LogsRecord;
import cn.aleestar.mapper.*;
import cn.aleestar.service.IArticleService;
import cn.aleestar.utils.CheckUtils;
import cn.aleestar.utils.HtmlTagFiltrationUtils;
import cn.aleestar.utils.RedisUtils;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class ArticleService implements IArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private TagMapper tagMapper;

    @Autowired
    private ArticleTagMapper articleTagMapper;

    @Autowired
    private ArticleCategoryMapper articleCategoryMapper;

    @Autowired
    private LogService logService;

    @Autowired
    private RecordService recordService;

    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private RedisUtils redisUtils;

    /**
     * 添加文章
     * @param article
     * @return
     */
    @Override
    @Transactional
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST, CacheConst.ARTICLE_COUNT}, allEntries = true, beforeInvocation = true)
    public Response save(Article article) {
        //过滤MD格式文章内容 - 设置摘要
        String summary = HtmlTagFiltrationUtils.filterHtmlTag(article.getHtml());
        StringBuffer sb = new StringBuffer(summary);
        article.setCharecter(summary.length());
        article.setSummary(sb.substring(0, sb.length() > 100? 100 : sb.length()));
        Date now = new Date();
        article.setCreateTime(now);
        article.setEditTime(now);
        if(article.getState() == ArticleStateEnum.PUBLISHED.getState()){
            article.setPublishTime(now);
        }

        if(articleMapper.insert(article) == 1){
            Integer articleId = articleMapper.findLastId();

            //查询所有的订阅者的邮箱
            String[] toForm = userService.findEmailArrBySubscribe();
            //给订阅者发送邮件
            emailService.sendHtmlMail(toForm, "Aleestar博客", "https://aleestar.cn/" + articleId + ".html", article.getTitle());

            if(setCategoryRef(articleId, article.getCategory()) && setTagRef(articleId, article.getTag())){
                return Response.info(ResponseEnum.OK);
            }
        }
        return Response.info(ResponseEnum.ERR);
    }

    /**
     * 删除文章
     * @param ids
     * @return
     */
    @Override
    @Transactional
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST, CacheConst.ARTICLE_COUNT}, allEntries = true, beforeInvocation = true)
    public Response delete(Integer... ids) {
        if(CheckUtils.isNullArr(ids)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }

        int num = 0;
        for(Integer id : ids){
            //删除文章
            articleMapper.deleteById(id);
            //删除文章的分类和标签关联
            deleteCategoryRelation(id);
            deleteTagRelation(id);
            num++;
        }

        if(num == ids.length){
            return Response.info(ResponseEnum.OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

    /**
     * 更新文章
     * @param article
     * @return
     */
    @Override
    @Transactional
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST, CacheConst.LINKS}, allEntries = true, beforeInvocation = true)
    public Response update(Article article) {
        Integer articleId = article.getId();
        Article oldArticle = articleMapper.selectById(articleId);
        findCategoryTag(oldArticle);

        //过滤MD格式文章内容 - 设置摘要
        String summary = HtmlTagFiltrationUtils.filterHtmlTag(article.getHtml());
        StringBuffer sb = new StringBuffer(summary);
        Date now = new Date();
        article.setCharecter(summary.length());
        article.setSummary(sb.substring(0, sb.length() > 100? 100 : sb.length()));
        article.setEditTime(now);
//        if(article.getState() == ArticleStateEnum.PUBLISHED.getState()){
//            article.setPublishTime(now);
//        }

        //更新分类关联
        if(!oldArticle.getCategory().equals(article.getCategory())){
            deleteCategoryRelation(articleId);
            setCategoryRef(articleId, article.getCategory());
        }

        //更新标签关联
        if(oldArticle.getTag() != article.getTag()){
            deleteTagRelation(articleId);
            setTagRef(articleId, article.getTag());
        }

        if(articleMapper.updateById(article) == 1){
            return Response.info(ResponseEnum.OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

    /**
     * 首次访问增加文章访问量
     * @param articleId
     * @param articleTitle
     * @param ipAddress
     * @return
     */
    @Override
    public Response addViews(Integer articleId, String articleTitle, String ipAddress) {
        User user = userService.findByIp(ipAddress);
        /**
         * 增加查看记录
         */
        if(!recordService.findExist(articleId, user.getId())){
            Record record = new Record();
            record.setUserId(user.getId());
            record.setArticleId(articleId);
            recordService.add(record);

            //增加访问量
            articleMapper.addViews(articleId);
            //清除文章缓存 文章列表缓存
            redisUtils.delete("article*");
        }

        //记录查看文章日志记录
        logService.save(LogsRecord.ARTICLE, articleTitle, ipAddress);
        return Response.info(ResponseEnum.OK);
    }

    /**
     * 增加喜欢量
     * @param articleId
     * @param ipAddress
     * @return
     */
    @Override
    public Response addLikes(Integer articleId, String ipAddress) {
        User user = userService.findByIp(ipAddress);

        if(recordService.findPraised(articleId, user.getId())){
            return Response.info(ResponseEnum.LIKE_ERR);
        }

        //更新喜欢字段为1
        recordService.updatePraised(articleId, user.getId());

        //增加访问量
        articleMapper.addLikes(articleId);
        //清除文章缓存 文章列表缓存
        redisUtils.delete("article*");

        //记录点赞日志
        logService.save(LogsRecord.LIKE, articleMapper.selectById(articleId).getTitle(), ipAddress);
        return Response.info(ResponseEnum.LIKE_OK);
    }

    /**
     * 更新评论
     * @param id
     */
    @Override
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST}, allEntries = true, beforeInvocation = true)
    public void updateComments(Integer id) {
        articleMapper.updateComments(id);
    }


    /**
     * 查询文章详情
     * @param articleId
     * @return
     */
    @Override
    @Transactional
    public Response findArticle(Integer articleId) {
           Map<String, Article> map = new HashMap<>();
        Article article = articleMapper.selectById(articleId);
        if(article == null){
            return Response.info(ResponseEnum.CONTENT_NOT_EXISTS);
        }
        findCategoryTag(article);
        map.put("article", article);
        map.put("previous", articleMapper.findPrevious(articleId));
        map.put("next", articleMapper.findNext(articleId));
        return Response.info(ResponseStatus.OK, map);
    }

    /**
     * 分页查询文章列表
     * @param pageCode
     * @param pageSize
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.ARTICLE_LIST, key = "'page_pageCode_' + #pageCode + '_pageSize_' + #pageSize")
    public Page<Article> page(Integer pageCode, Integer pageSize) {
        Page<Article> page = new Page<>(pageCode, pageSize);
        page.setRecords(articleMapper.findPageByState(ArticleStateEnum.PUBLISHED.getState(), page));

        page.getRecords().forEach((article) -> {
            findCategoryTag(article);
        });
        return page;
    }

    /**
     * 查询文章总数
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.ARTICLE_COUNT)
    public Integer findCount() {
        return articleMapper.findCount();
    }

    /**
     * 根据分类id查询文章列表
     * @param pageCode
     * @param pageSize
     * @param name
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.ARTICLE_LIST, key = "'page_category_name=' + #name + ',pageCode='+#pageCode+',pageSize='+#pageSize")
    public Page<Article> findPageByCategory(Integer pageCode, Integer pageSize, String name) {
        Page<Article> page = new Page<>(pageCode, pageSize);
        page.setRecords(articleMapper.findPageByCategory(name, page));

        page.getRecords().forEach((article) -> {
            findCategoryTag(article);
        });
        return page;
    }

    /**
     * 根据分类id查询文章列表
     * @param pageCode
     * @param pageSize
     * @param tagName
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.ARTICLE_LIST, key = "'page_tag_name=' + #tagName + ',pageCode='+#pageCode+',pageSize='+#pageSize")
    public Page<Article> findPageByTag(Integer pageCode, Integer pageSize, String tagName) {
        Page<Article> page = new Page<>(pageCode, pageSize);
        page.setRecords(articleMapper.findPageByTag(tagName, page));

        page.getRecords().forEach((article) -> {
            findCategoryTag(article);
        });
        return page;
    }

    /**
     * 查询热门文章
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.HOT_ARTICLE_LIST)
    public List<Article> findHot() {
        List<Article> articleList = articleMapper.findHot();
        articleList.forEach((article) -> {
            findCategoryTag(article);
        });
        return articleList;
    }

    /**
     * 随机产生五篇文章
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.ARTICLE_RAND)
    public List<Article> findRand() {
        List<Article> articleList = articleMapper.findAll();
        List<Article> result = new ArrayList<>();

        if(articleList.size() > 0){
            int len = articleList.size() >= 5? 5 : articleList.size();
            for(int i = 0; i < len; i++){
                int index = (int)Math.floor(Math.random()*articleList.size());
                result.add(articleList.get(index));
                articleList.remove(index);
            }
        }
        result.forEach((article) -> {
            findCategoryTag(article);
        });
        return result;
    }

    /**
     * 归档
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.ARTICLE_LIST, key = "'archives'")
    public List<JSONObject> findArchives() {
        List<JSONObject> archivesList = new ArrayList<>();
        //查询所有年月
        List<String> dateList = articleMapper.findDateList();
        for(String time : dateList){
            JSONObject o = new JSONObject();
            o.put("time", time);
            o.put("articleList", articleMapper.findByDate(time));
            archivesList.add(o);
        }
        return archivesList;
    }

    @Override
    public Page<Article> findDrafts(Integer pageCode, Integer pageSize) {
        Page<Article> page = new Page<>(pageCode, pageSize);
        page.setRecords(articleMapper.findDrafts(page));

        page.getRecords().forEach((article) -> {
            findCategoryTag(article);
        });
        return page;
    }

    @Override
    public Page<Article> findRecycle(Integer pageCode, Integer pageSize) {
        Page<Article> page = new Page<>(pageCode, pageSize);
        page.setRecords(articleMapper.findRecycle(page));

        page.getRecords().forEach((article) -> {
            findCategoryTag(article);
        });
        return page;
    }

    @Override
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST, CacheConst.ARTICLE_COUNT}, allEntries = true, beforeInvocation = true)
    public Response moveRecycle(Integer id) {
        articleMapper.moveRecycle(id);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    public Response findLikesCount(Integer id) {
        return Response.info(ResponseEnum.OK, recordService.findPraisedCount(id));
    }

    @Override
    public Page<Article> findSearch(Integer pageCode, Integer pageSize, String search) {
        Page<Article> page = new Page<>(pageCode, pageSize);
        page.setRecords(articleMapper.findSearch(search, page));

        page.getRecords().forEach((article) -> {
            findCategoryTag(article);
        });
        return page;
    }

    @Override
    public Integer findCommentsCount() {
        return articleMapper.findCommentsCount();
    }


    /**
     * 更新查看量
     *
     * 遍历日志查看是否查看过该文章 如果没有则增加查看次数
     * @param id
     */
//    private void addViews(Integer id, String content) {
//        Log log = logService.findByUserIdAndView(content);
//        if(log == null){
//            articleMapper.addViews(id);
//            //清除文章缓存 文章列表缓存
//            redisUtils.delete("article*");
//        }
//    }


    /**==============================关联关系处理==============================**/


    /**
     * 添加文章与分类的关联
     * @param articleId
     * @param categoryName
     * @return
     */
    @Transactional
    protected boolean setCategoryRef(Integer articleId, String categoryName){
        Category category = categoryMapper.findByName(categoryName);
        ArticleCategory articleCategory = new ArticleCategory();
        articleCategory.setArticleId(articleId)
                       .setCategoryId(category.getId());
        int affected = articleCategoryMapper.insert(articleCategory);
        //分类下的文章数量 +1
        categoryMapper.addCount(categoryName);
        return  affected == 1;
    }

    /**
     * 添加文章与标签的关联
     * @param articleId
     * @param tagsArr
     * @return
     */
    @Transactional
    protected boolean setTagRef(Integer articleId, String[] tagsArr){
        //判断是否有标签
        if(tagsArr == null){
            return true;
        }

        int sum = 0;
        for(String tagName : tagsArr){
            Tag tag = tagMapper.findByName(tagName);
            if(tag == null){
                tag = new Tag();
                tag.setName(tagName);
                tagMapper.insert(tag);
                tag = tagMapper.findByName(tagName);
            }

            ArticleTag articleTag = new ArticleTag();
            articleTag.setArticleId(articleId)
                    .setTagId(tag.getId());
            sum += articleTagMapper.insert(articleTag);
            //标签下的文章数量 +1
            tagMapper.addCount(tagName);
        }
        return sum == tagsArr.length;
    }

    /**
     * 删除文章和分类的关联
     * @param articleId
     */
    @Transactional
    public void deleteCategoryRelation(Integer articleId){
        ArticleCategory articleCategory = articleCategoryMapper.findByArticleId(articleId);
        Category category = categoryMapper.selectById(articleCategory.getCategoryId());

        //删除文章-分类表的关联
        articleCategoryMapper.deleteByArticleId(articleId);
        //减少该分类下的文章数量
        categoryMapper.subCount(category.getName());
    }

    /**
     * 删除文章和标签的关联
     * @param articleId
     */
    @Transactional
    public void deleteTagRelation(Integer articleId){
        List<ArticleTag> articleTagList = articleTagMapper.findByArticleId(articleId);

        articleTagList.forEach((item) -> {
            Tag tag = tagMapper.selectById(item.getTagId());
            //删除文章-标签表的关联
            articleTagMapper.deleteByArticleId(articleId);
            //减少该标签下的文章数量
            tagMapper.subCount(tag.getName());
        });
    }



    /**
     * 遍历查询文章的分类和标签信息并存入文章信息中
     * @param article
     */
    public void findCategoryTag(Article article){
        Integer articleId = article.getId();
        ArticleCategory articleCategory = articleCategoryMapper.findByArticleId(articleId);

        Category category = categoryMapper.selectById(articleCategory.getCategoryId());
        article.setCategory(category.getName());

        List<ArticleTag> articleTagList = articleTagMapper.findByArticleId(articleId);
        //拼接标签
        List<String> tags = new ArrayList<String>();
        articleTagList.forEach((item) -> {
            Tag tag = tagMapper.selectById(item.getTagId());
            tags.add(tag.getName());
        });
        String[] tagsArr = new String[tags.size()];
        article.setTag(tags.toArray(tagsArr));
    }

}
