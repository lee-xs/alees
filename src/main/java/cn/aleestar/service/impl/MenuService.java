package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.Menu;
import cn.aleestar.entity.Slide;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.MenuMapper;
import cn.aleestar.service.IMenuService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class MenuService extends ServiceImpl<MenuMapper, Menu> implements IMenuService {

    @Autowired
    private MenuMapper menuMapper;

    @Override
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    public Response updateSortUp(Menu menu) {
        Menu menuTmp = menuMapper.getUp(menu.getSort());
        if(ObjectUtils.isEmpty(menuTmp)){
            return Response.err("已是最高排序");
        }
        //排序反转
        rollbackSort(menu, menuTmp);
        return Response.info(ResponseEnum.OK);
    }

    @Override
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    public Response updateSortNext(Menu menu) {
        Menu menuTmp = menuMapper.getNext(menu.getSort());
        if(ObjectUtils.isEmpty(menuTmp)){
            return Response.info(ResponseStatus.ERR, "已是最低排序");
        }
        //排序反转
        rollbackSort(menu, menuTmp);
        return Response.info(ResponseEnum.OK);
    }

    //排序反转
    private void rollbackSort(Menu menu, Menu menuTmp){
        menuMapper.updateSort(menu.getId(), menuTmp.getSort());
        menuMapper.updateSort(menuTmp.getId(), menu.getSort());
    }
}
