package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.Slide;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.SlideMapper;
import cn.aleestar.service.ISlideService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class SlideService extends ServiceImpl<SlideMapper, Slide> implements ISlideService {

    @Autowired
    private SlideMapper slideMapper;

    @Override
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    public Response updateSortUp(Slide slide) {
        Slide slideTmp = slideMapper.getUp(slide.getSort());
        if(ObjectUtils.isEmpty(slideTmp)){
            return Response.err("已是最高排序");
        }
        //排序反转
        rollbackSort(slide, slideTmp);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    public Response updateSortNext(Slide slide) {
        Slide slideTmp = slideMapper.getNext(slide.getSort());
        if(ObjectUtils.isEmpty(slideTmp)){
            return Response.info(ResponseStatus.ERR, "已是最低排序");
        }
        //排序反转
        rollbackSort(slide, slideTmp);
        return Response.info(ResponseEnum.OK);
    }

    //排序反转
    private void rollbackSort(Slide slide, Slide slideTmp){
        slideMapper.updateSort(slide.getId(), slideTmp.getSort());
        slideMapper.updateSort(slideTmp.getId(), slide.getSort());
    }

}
