package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.Links;
import cn.aleestar.entity.Slide;
import cn.aleestar.enums.LinksStatus;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.LinksMapper;
import cn.aleestar.service.ILinksService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class LinksService extends ServiceImpl<LinksMapper, Links> implements ILinksService {

    @Autowired
    private LinksMapper linksMapper;

    @Override
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    public Response updateSortUp(Links links) {
        Links linksTmp = linksMapper.getUp(links.getSort());
        if(ObjectUtils.isEmpty(linksTmp)){
            return Response.err("已是最高排序");
        }
        //排序反转
        rollbackSort(links, linksTmp);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    public Response updateSortNext(Links links) {
        Links linksTmp = linksMapper.getNext(links.getSort());
        if(ObjectUtils.isEmpty(linksTmp)){
            return Response.info(ResponseStatus.ERR, "已是最低排序");
        }
        //排序反转
        rollbackSort(links, linksTmp);
        return Response.info(ResponseEnum.OK);
    }

    //排序反转
    private void rollbackSort(Links links, Links linksTmp){
        linksMapper.updateSort(links.getId(), linksTmp.getSort());
        linksMapper.updateSort(linksTmp.getId(), links.getSort());
    }

}
