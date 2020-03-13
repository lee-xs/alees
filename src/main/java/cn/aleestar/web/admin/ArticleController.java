package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Article;
import cn.aleestar.service.impl.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @PostMapping
    public Response save(@RequestBody Article article){
        return articleService.save(article);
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
