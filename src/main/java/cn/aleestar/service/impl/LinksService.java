package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.Links;
import cn.aleestar.entity.Slide;
import cn.aleestar.enums.LinksStateEnum;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.LinksMapper;
import cn.aleestar.service.ILinksService;
import cn.aleestar.utils.CheckUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.models.auth.In;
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
    @CacheEvict(value = {CacheConst.LINKS, CacheConst.LINKS_COUNT}, allEntries = true, beforeInvocation = true)
    public Response add(Links links) {
        links.setSort(linksMapper.findLastSort() + 1);
        if(linksMapper.insert(links) == 0){
            return Response.info(ResponseEnum.ERR);
        }
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @Cacheable(value = CacheConst.LINKS_COUNT)
    public Integer findCount() {
        return linksMapper.findCount();
    }

    @Override
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    public Response updateSortUp(Integer id, Integer sort) {
        Links links = linksMapper.findUpSort(sort);
        if(links == null){
            return Response.info(ResponseStatus.ERR, "已是最高排序");
        }

        linksMapper.updateSort(id, links.getSort());
        linksMapper.updateSort(links.getId(), sort);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    public Response updateSortNext(Integer id, Integer sort) {
        Links links = linksMapper.findNextSort(sort);
        if(links == null){
            return Response.info(ResponseStatus.ERR, "已是最低排序");
        }

        linksMapper.updateSort(id, links.getSort());
        linksMapper.updateSort(links.getId(), sort);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = {CacheConst.LINKS, CacheConst.LINKS_COUNT}, allEntries = true, beforeInvocation = true)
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
        links.setSort(linksMapper.findLastSort() + 1);
        return Response.info(ResponseEnum.CHECK_PENDING, linksMapper.insert(links));
    }

    /**
     * 更新友链状态
     * @param id
     * @return
     */
    @Override
    @CacheEvict(value = {CacheConst.LINKS, CacheConst.LINKS_COUNT}, allEntries = true, beforeInvocation = true)
    public Response updateState(Integer id, Integer state) {
        if(linksMapper.updateState(id, state) == 0){
            return Response.info(ResponseEnum.ERR);
        }
        return Response.info(ResponseEnum.OK);
    }

    /**
     * 删除
     * @param ids
     * @return
     */
    @Override
    @Transactional
    @CacheEvict(value = {CacheConst.LINKS, CacheConst.LINKS_COUNT}, allEntries = true, beforeInvocation = true)
    public Response delete(Integer... ids) {
        if(CheckUtils.isNullArr(ids)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        int index = 0;
        for(Integer id : ids){
            linksMapper.deleteById(id);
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

    @Override
    public Page<Links> findPage(Integer pageCode, Integer pageSize) {
        Page<Links> page = new Page<>(pageCode, pageSize);
        page.setRecords(linksMapper.findPage(page));

        return page;
    }

    @Override
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    public Response update(Links links) {
        return Response.info(ResponseEnum.OK, linksMapper.updateById(links));
    }



}
