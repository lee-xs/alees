package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.ArticleService;
import cn.aleestar.service.impl.UserService;
import cn.aleestar.utils.CheckUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class FrontArticleController {

    @Autowired
    private ArticleService articleService;

    @Autowired
    private UserService userService;

    @GetMapping("/page")
    public Response page(@RequestParam("pageCode") Integer pageCode,
                         @RequestParam("pageSize") Integer pageSize){
        if(CheckUtils.isNullInt(pageSize)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        return Response.info(ResponseEnum.OK, articleService.page(pageCode, pageSize));
    }

    @GetMapping("/{id}")
    public Response findById(@PathVariable Integer id){
        return articleService.findArticle(id);
    }

    @PostMapping("/views")
    public Response addViews(@RequestParam("articleId")  Integer articleId, @RequestParam("articleTitle") String articleTitle, @RequestParam("ipAddress") String ipAddress){
        return articleService.addViews(articleId, articleTitle, ipAddress);
    }

    @PostMapping("/likes")
    public Response addLikes(@RequestParam("articleId") Integer articleId, @RequestParam("ipAddress") String ipAddress){
        return articleService.addLikes(articleId, ipAddress);
    }

    @PutMapping("/comments/{articleId}")
    public void addComments(@PathVariable("articleId") Integer articleId){
        articleService.updateComments(articleId);
    }

    @GetMapping("/likes/{id}")
    public Response findLikesCount(@PathVariable Integer id){
        return articleService.findLikesCount(id);
    }

    /**
     * 根据分类查询文章列表
     * @param pageCode
     * @param pageSize
     * @param name
     * @return
     */
    @GetMapping("/category")
    public Response findPageByCategory(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize,
            @RequestParam("name") String name){
        if(CheckUtils.isNullInt(pageSize)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        return Response.info(ResponseEnum.OK, articleService.findPageByCategory(pageCode, pageSize, name));
    }

    /**
     * 根据标签查询文章列表
     * @param pageCode
     * @param pageSize
     * @param tagName
     * @return
     */
    @GetMapping("/tag")
    public Response findPageByTag(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize,
            @RequestParam("name") String tagName){
        if(CheckUtils.isNullInt(pageSize)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        return Response.info(ResponseEnum.OK, articleService.findPageByTag(pageCode, pageSize, tagName));
    }

    @GetMapping("/hot")
    public Response findHot(){
        return Response.info(ResponseEnum.OK, articleService.findHot());
    }

    @GetMapping("/rand")
    public Response findRand(){
        return Response.info(ResponseEnum.OK, articleService.findRand());
    }

    @GetMapping("/archives")
    public Response findArchives(){
        return Response.info(ResponseEnum.OK, articleService.findArchives());
    }

    @GetMapping("/drafts")
    public Response findDrafts(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
        if(CheckUtils.isNullInt(pageSize)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        return Response.info(ResponseEnum.OK, articleService.findDrafts(pageCode, pageSize));
    }

    @GetMapping("/recycle")
    public Response findRecycle(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
        if(CheckUtils.isNullInt(pageSize)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        return Response.info(ResponseEnum.OK, articleService.findRecycle(pageCode, pageSize));
    }

    @GetMapping("/search")
    public Response findSearch(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize,
            @RequestParam("search") String search){
        if(CheckUtils.isNullInt(pageSize)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        return Response.info(ResponseEnum.OK, articleService.findSearch(pageCode, pageSize, search));
    }

}
