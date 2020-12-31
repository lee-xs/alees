package cn.aleestar.web.front;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Tag;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.TagService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/tag")
@RestController
public class FrontTagController {

    @Autowired
    private TagService tagService;

    @ApiOperation("标签列表")
    @Cacheable(value = CacheConst.TAG)
    @GetMapping("/s/list")
    public Response page(){
        QueryWrapper<Tag> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("count");
        return Response.ok(tagService.list(queryWrapper));
    }

    @ApiOperation("标签分页列表")
    @GetMapping("/s/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        Page<Tag> page = new Page(pageCode, pageSize);
        return Response.ok(tagService.page(page));
    }

}
