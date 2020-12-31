package cn.aleestar.web.front;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Classify;
import cn.aleestar.service.impl.ClassifyService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/classify")
@RestController
public class FrontClassifyController {

    @Autowired
    private ClassifyService classifyService;

    @ApiOperation("分类列表")
    @Cacheable(value = CacheConst.CATEGORY)
    @GetMapping("/s/list")
    public Response list(){
        return Response.ok(classifyService.list());
    }

    @ApiOperation("分类列表")
    @GetMapping("/s/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        Page<Classify> page = new Page(pageCode, pageSize);
        return Response.ok(classifyService.page(page));
    }

}
