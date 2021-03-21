package cn.alees.service.impl;

import cn.alees.dto.Response;
import cn.alees.entity.Links;
import cn.alees.enums.ResponseEnum;
import cn.alees.mapper.LinksMapper;
import cn.alees.service.ILinksService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
public class LinksService extends ServiceImpl<LinksMapper, Links> implements ILinksService {

    @Autowired
    private LinksMapper linksMapper;

    @Override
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
    public Response updateSortNext(Links links) {
        Links linksTmp = linksMapper.getNext(links.getSort());
        if(ObjectUtils.isEmpty(linksTmp)){
            return Response.err("已是最低排序");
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
