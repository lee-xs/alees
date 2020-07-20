package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.Menu;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.MenuMapper;
import cn.aleestar.service.IMenuService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService implements IMenuService {

    @Autowired
    private MenuMapper menuMapper;

    @Override
    @Cacheable(value = CacheConst.MENU)
    public List<Menu> findAll() {
        return menuMapper.findAll();
    }

    @Override
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    public Response save(Menu menu) {
        menu.setSort(menuMapper.findLastSort() + 1);
        if(menuMapper.insert(menu) == 0){
            return Response.info(ResponseEnum.ERR);
        }
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    public Response delete(Integer id) {
        return Response.info(ResponseEnum.OK, menuMapper.deleteById(id));
    }

    @Override
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    public Response update(Menu menu) {
        return Response.info(ResponseEnum.OK, menuMapper.updateById(menu));
    }

    @Override
    public Page<Menu> findPage(Integer pageCode, Integer pageSize) {
        Page<Menu> page = new Page<>(pageCode, pageSize);
        page.setRecords(menuMapper.findPage(page));

        return page;
    }

    @Override
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    public Response updateState(Integer id, Integer state) {
        menuMapper.updateState(id, state);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    public Response updateSortUp(Integer id, Integer sort) {
        Menu menu = menuMapper.findUpSort(sort);
        if(menu == null){
            return Response.info(ResponseStatus.ERR, "已是最高排序");
        }

        menuMapper.updateSort(id, menu.getSort());
        menuMapper.updateSort(menu.getId(), sort);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    public Response updateSortNext(Integer id, Integer sort) {
        Menu menu = menuMapper.findNextSort(sort);
        if(menu == null){
            return Response.info(ResponseStatus.ERR, "已是最低排序");
        }

        menuMapper.updateSort(id, menu.getSort());
        menuMapper.updateSort(menu.getId(), sort);
        return Response.info(ResponseEnum.OK);
    }
}
