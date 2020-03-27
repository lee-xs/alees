package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Article;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.ArticleService;
import cn.aleestar.utils.CheckUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @PostMapping
    public Response save(@RequestBody Article article){
        return articleService.save(article);
    }

    @DeleteMapping("/recycle/{id}")
    public Response moveRecycle(@PathVariable Integer id){
        return articleService.moveRecycle(id);
    }

    @DeleteMapping
    public Response delete(@RequestBody Integer... ids){
        return articleService.delete(ids);
    }

    @PutMapping
    public Response update(@RequestBody Article article){
        return articleService.update(article);
    }

}
