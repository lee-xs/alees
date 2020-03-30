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
        if(slideMapper.findSortExists(slide.getSort())){
            return Response.info(ResponseStatus.ERR, "排序编号已存在");
        }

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
        Slide oldSlide = slideMapper.selectById(slide.getId());
        if(oldSlide.getSort() != slide.getSort() && slideMapper.findSortExists(slide.getSort())){
            return Response.info(ResponseStatus.ERR, "排序编号已存在");
        }
        return Response.info(ResponseEnum.OK, slideMapper.updateById(slide));
    }
}
