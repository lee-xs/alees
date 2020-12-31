package cn.aleestar.web.front;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Slide;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.SlideService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springfox.documentation.annotations.Cacheable;

@RequestMapping("/slide")
@RestController
public class FrontSlideController {

    @Autowired
    private SlideService slideService;

    @ApiOperation("幻灯片列表")
    @Cacheable(value = CacheConst.SLIDE)
    @GetMapping("/s/list")
    public Response list(){
        QueryWrapper<Slide> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("sort");
        return Response.ok(slideService.list(queryWrapper));
    }

}
