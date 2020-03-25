package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Tag;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.TagMapper;
import cn.aleestar.service.ITagService;
import cn.aleestar.utils.CheckUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TagService implements ITagService {

    @Autowired
    private TagMapper tagMapper;

    @Override
    @CacheEvict(value = CacheConst.TAG, allEntries = true, beforeInvocation = true)
    public Response save(String name) {
        if(CheckUtils.isNullStr(name)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        Tag tag = tagMapper.findByName(name);
        if(tag != null){
            return Response.info(ResponseEnum.CONTENT_EXISTS);
        }
        tag = new Tag();
        tag.setName(name);
        if(tagMapper.insert(tag) == 1){
            return Response.info(ResponseEnum.OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

    @Override
    @Transactional
    @CacheEvict(value = CacheConst.TAG, allEntries = true, beforeInvocation = true)
    public Response delete(Integer... ids) {
        if(CheckUtils.isNullArr(ids)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        int sum = 0;
        for(Integer id : ids){
            sum += tagMapper.deleteById(id);
        }
        if(ids.length == sum){
            return Response.info(ResponseEnum.DELETE_OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

    @Override
    @CacheEvict(value = CacheConst.TAG, allEntries = true, beforeInvocation = true)
    public Response update(Tag tag) {
        if(CheckUtils.isNullStr(tag.getName())){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }

        if(tagMapper.updateById(tag) == 1){
            return Response.info(ResponseEnum.OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

    @Override
    public void addCount(String name) {
        tagMapper.addCount(name);
    }

    @Override
    public void subCount(String name) {
        tagMapper.subCount(name);
    }

    @Override
    public Tag findByName(String name) {
        return tagMapper.findByName(name);
    }

    /**
     * 查询全部标签 按文章数量排序
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.TAG)
    public List<Tag> findAll() {
        return tagMapper.findAll();
    }

    @Override
    public Page<Tag> findPage(Integer pageCode, Integer pageSize) {
        Page<Tag> page = new Page<>(pageCode, pageSize);
        page.setRecords(tagMapper.findPage(page));

        return page;
    }

}
