package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Category;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.CategoryMapper;
import cn.aleestar.service.ICategoryService;
import cn.aleestar.utils.CheckUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService implements ICategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    @CacheEvict(value = CacheConst.CATEGORY, allEntries = true, beforeInvocation = true)
    public Response save(String name) {
        if(CheckUtils.isNullStr(name)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        Category category = categoryMapper.findByName(name);
        if(category != null){
            return Response.info(ResponseEnum.CONTENT_EXISTS);
        }
        category = new Category();
        category.setName(name);
        if(categoryMapper.insert(category) == 1){
            return Response.info(ResponseEnum.OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

    @Override
    @Transactional
    @CacheEvict(value = CacheConst.CATEGORY, allEntries = true, beforeInvocation = true)
    public Response delete(Integer... ids) {
        if(CheckUtils.isNullArr(ids)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        int sum = 0;
        for(Integer id : ids){
            sum += categoryMapper.deleteById(id);
        }
        if(ids.length == sum){
            return Response.info(ResponseEnum.DELETE_OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

    @Override
    @CacheEvict(value = CacheConst.CATEGORY, allEntries = true, beforeInvocation = true)
    public Response update(Category category) {
        if(CheckUtils.isNullStr(category.getName())){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }

        if(categoryMapper.updateById(category) == 1){
            return Response.info(ResponseEnum.OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

    @Override
    @Cacheable(value = CacheConst.CATEGORY)
    public List<Category> findAll() {
        return categoryMapper.findAll();
    }

    @Override
    public Category findByName(String name) {
        return categoryMapper.findByName(name);
    }

    @Override
    public Page<Category> findPage(Integer pageCode, Integer pageSize) {
        Page<Category> page = new Page<>(pageCode, pageSize);
        page.setRecords(categoryMapper.findPage(page));

        return page;
    }

    @Override
    public void addCount(String name) {
        categoryMapper.addCount(name);
    }

    @Override
    public void subCount(String name) {
        categoryMapper.subCount(name);
    }

}
