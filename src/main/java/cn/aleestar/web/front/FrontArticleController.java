package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.ArticleService;
import cn.aleestar.utils.CheckUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class FrontArticleController {

    @Autowired
    private ArticleService articleService;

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
        return Response.info(ResponseEnum.OK, articleService.findArticle(id));
    }

    @PostMapping("/{id}")
    public Response addLikes(@PathVariable Integer id){
        return articleService.addLikes(id);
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
            @RequestParam("tagName") String tagName){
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

}
