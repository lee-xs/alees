package cn.alees.service.impl;

import cn.alees.dto.CacheConst;
import cn.alees.dto.Response;
import cn.alees.entity.Slide;
import cn.alees.enums.ResponseEnum;
import cn.alees.mapper.SlideMapper;
import cn.alees.service.ISlideService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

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
            return Response.err("已是最低排序");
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
