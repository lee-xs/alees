package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Menu;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface IMenuService extends ISortService {

    /**
     * 查所有导航菜单
     * @return
     */
    List<Menu> findAll();

    /**
     * 添加导航
     * @param menu
     * @return
     */
    Response save(Menu menu);

    /**
     * 删除导航
     * @param id
     * @return
     */
    Response delete(Integer id);

    /**
     * 修改导航
     * @param menu
     * @return
     */
    Response update(Menu menu);

    /**
     * 导航分页
     * @param pageCode
     * @param pageSize
     * @return
     */
    Page<Menu> findPage(Integer pageCode, Integer pageSize);

    /**
     * 修改导航状态
     * @param id
     * @param state
     * @return
     */
    Response updateState(Integer id, Integer state);

}
