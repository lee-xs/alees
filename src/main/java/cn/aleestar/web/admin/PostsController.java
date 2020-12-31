package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Posts;
import cn.aleestar.service.impl.PostsService;
import cn.aleestar.web.BaseController;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags="后端文章处理")
@RestController
@RequestMapping("/admin/posts")
public class PostsController extends BaseController {

    @Autowired
    private PostsService postsService;

    @ApiOperation("新增文章")
    @RequiresPermissions("posts:insert")
    @PostMapping("/i")
    public Response insert(@RequestBody Posts posts){
        return postsService.insert(posts);
    }

    @ApiOperation("删除文章")
    @RequiresPermissions("posts:delete")
    @DeleteMapping("/d")
    public Response delete(@RequestBody List<String> ids) {
        return postsService.delete(ids);
    }

    @ApiOperation("移送到回收站")
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST, CacheConst.ARTICLE_COUNT}, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("posts:delete")
    @PutMapping("/move/{id}")
    public Response move(@PathVariable String id){
        LambdaUpdateWrapper<Posts> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.set(Posts::getStatus, "2");
        lambdaUpdateWrapper.eq(Posts::getId, id);
        postsService.update(lambdaUpdateWrapper);
        return Response.ok();
    }

    @ApiOperation("更新文章")
    @RequiresPermissions("posts:update")
    @PutMapping("/u")
    public Response update(@RequestBody Posts posts) {
        return postsService.update(posts);
    }

}
