package cn.alees.service.impl;

import cn.alees.dto.Response;
import cn.alees.entity.Menu;
import cn.alees.enums.ResponseEnum;
import cn.alees.mapper.MenuMapper;
import cn.alees.service.IMenuService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

@Service
public class MenuService extends ServiceImpl<MenuMapper, Menu> implements IMenuService {

    @Autowired
    private MenuMapper menuMapper;

    @Override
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
    public Response updateSortNext(Menu menu) {
        Menu menuTmp = menuMapper.getNext(menu.getSort());
        if(ObjectUtils.isEmpty(menuTmp)){
            return Response.err("已是最低排序");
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
