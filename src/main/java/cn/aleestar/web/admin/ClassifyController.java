package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Classify;
import cn.aleestar.entity.Slide;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.ClassifyService;
import cn.aleestar.utils.SnowFlakeUtils;
import cn.aleestar.web.BaseController;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/classify")
public class ClassifyController extends BaseController {

    @Autowired
    private ClassifyService classifyService;

    @ApiOperation("新增分类")
    @CacheEvict(value = CacheConst.CATEGORY, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("classify:insert")
    @PostMapping("/i/{name}")
    public Response insert(@PathVariable String name){
        Classify classify = new Classify();
        classify.setId(String.valueOf(SnowFlakeUtils.nextId()));
        classify.setName(name);
        if(exist(classify)){
            return Response.info(ResponseEnum.CONTENT_EXISTS);
        }

        classifyService.save(classify);
        return Response.ok();
    }

    @ApiOperation("删除分类")
    @CacheEvict(value = CacheConst.CATEGORY, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("classify:delete")
    @DeleteMapping("/d")
    public Response delete(@RequestBody List<String> ids){
        classifyService.removeByIds(ids);
        return Response.ok();
    }

    @ApiOperation("更新分类")
    @CacheEvict(value = CacheConst.CATEGORY, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("classify:update")
    @PutMapping("/u")
    public Response update(@RequestBody Classify classify){
        if(exist(classify)){
            return Response.info(ResponseEnum.CONTENT_EXISTS);
        }
        classifyService.updateById(classify);
        return Response.ok();
    }

    private boolean exist(Classify classify){
        LambdaQueryWrapper<Classify> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Classify::getName, classify.getName());
        lambdaQueryWrapper.ne(Classify::getName, classify.getId());
        Classify classifyTmp = classifyService.getOne(lambdaQueryWrapper);
        return ObjectUtils.isNotEmpty(classifyTmp);
    }

}
