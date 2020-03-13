package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Links;
import cn.aleestar.enums.LinksStateEnum;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.LinksMapper;
import cn.aleestar.service.ILinksService;
import cn.aleestar.utils.CheckUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class LinksService implements ILinksService {

    @Autowired
    private LinksMapper linksMapper;

    @Override
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    public Response save(Links links) {
        //判断用户提交的友链信息是否有空值
        if(links.getName() == null
                || links.getUrl() == null
                || links.getLogo() == null
                || links.getEmail() == null){
            return Response.info(ResponseEnum.PARAMETER_IS_NULL);
        }
        //设置友链的状态为待审核
        links.setState(LinksStateEnum.AUDIT.getState());
        links.setCreated(new Date());
        return Response.info(ResponseEnum.OK, linksMapper.insert(links));
    }

    /**
     * 更新友链至正常状态
     * @param id
     * @return
     */
    @Override
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    public Response updateState(Integer id) {
        if(linksMapper.updateState(id, LinksStateEnum.NORMAL.getState()) == 0){
            return Response.info(ResponseEnum.ERR);
        }
        return Response.info(ResponseEnum.OK);
    }

    /**
     * 假性删除
     *
     * 将友链状态修改至 取消 删除 2
     * @param ids
     * @return
     */
    @Override
    @Transactional
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    public Response delete(Integer... ids) {
        if(CheckUtils.isNullArr(ids)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        int index = 0;
        for(Integer id : ids){
            linksMapper.updateState(id, LinksStateEnum.CANCEL.getState());
            index++;
        }
        if(ids.length != index){
            return Response.info(ResponseEnum.ERR);
        }
        return Response.info(ResponseEnum.OK);
    }

    /**
     * 查询所有的友情链接的列表
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.LINKS)
    public List<Links> findAll() {
        return linksMapper.findAll();
    }


}
