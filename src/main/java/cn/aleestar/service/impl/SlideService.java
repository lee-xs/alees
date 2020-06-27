package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.Slide;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.SlideMapper;
import cn.aleestar.service.ISlideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SlideService implements ISlideService {

    @Autowired
    private SlideMapper slideMapper;

    /**
     * 添加幻灯片
     * @param slide
     * @return
     */
    @Override
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    public Response save(Slide slide) {
        slide.setSort(slideMapper.findLastSort() + 1);
        if(slideMapper.insert(slide) == 0){
            return Response.info(ResponseEnum.ERR);
        }
        return Response.info(ResponseEnum.OK);
    }

    /**
     * 查询全部幻灯片
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.SLIDE)
    public List<Slide> findSlideAll() {
        return slideMapper.findSlideAll();
    }

    /**
     * 删除幻灯片
     * @param id
     * @return
     */
    @Override
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    public Response delete(Integer id) {
        return Response.info(ResponseEnum.OK, slideMapper.deleteById(id));
    }

    /**
     * 更新幻灯片
     * @param slide
     * @return
     */
    @Override
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    public Response update(Slide slide) {
        return Response.info(ResponseEnum.OK, slideMapper.updateById(slide));
    }

    @Override
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    public Response updateSortUp(Integer id, Integer sort) {
        Slide slide = slideMapper.findUpSort(sort);
        if(slide == null){
            return Response.info(ResponseStatus.ERR, "已是最高排序");
        }

        slideMapper.updateSort(id, slide.getSort());
        slideMapper.updateSort(slide.getId(), sort);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    public Response updateSortNext(Integer id, Integer sort) {
        Slide slide = slideMapper.findNextSort(sort);
        if(slide == null){
            return Response.info(ResponseStatus.ERR, "已是最低排序");
        }

        slideMapper.updateSort(id, slide.getSort());
        slideMapper.updateSort(slide.getId(), sort);
        return Response.info(ResponseEnum.OK);
    }
}
