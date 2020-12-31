package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Tag;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.TagService;
import cn.aleestar.utils.SnowFlakeUtils;
import cn.aleestar.web.BaseController;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/tag")
public class TagController extends BaseController {

    @Autowired
    private TagService tagService;

    @ApiOperation("新增标签")
    @CacheEvict(value = CacheConst.TAG, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("tag:insert")
    @PostMapping("/i/{name}")
    public Response save(@PathVariable String name){
        Tag tag = new Tag();
        tag.setId(String.valueOf(SnowFlakeUtils.nextId()));
        tag.setName(name);
        if(existTag(tag)){
            return Response.err("标签已存在");
        }
        tagService.save(tag);
        return Response.ok();
    }

    @ApiOperation("批量删除标签")
    @CacheEvict(value = CacheConst.TAG, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("tag:delete")
    @DeleteMapping("/d")
    public Response delete(@RequestBody List<String> ids){
        tagService.removeByIds(ids);
        return Response.ok();
    }

    @ApiOperation("更新标签")
    @CacheEvict(value = CacheConst.TAG, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("tag:update")
    @PutMapping("/u")
    public Response update(@RequestBody Tag tag){
        if(existTag(tag)){
            return Response.err("标签已存在");
        }
        tagService.updateById(tag);
        return Response.ok();
    }

    private boolean existTag(Tag tag){
        LambdaQueryWrapper<Tag> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Tag::getName, tag.getName());
        lambdaQueryWrapper.ne(Tag::getId, tag.getId());
        Tag tagTmp = tagService.getOne(lambdaQueryWrapper);
        return ObjectUtils.isNotEmpty(tagTmp);
    }


}
