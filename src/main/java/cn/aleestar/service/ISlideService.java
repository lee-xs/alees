package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Slide;

import java.util.List;

public interface ISlideService {

    /**
     * 添加幻灯片
     * @param slide
     * @return
     */
    Response save(Slide slide);

    /**
     * 查询全部幻灯片
     * @return
     */
    List<Slide> findSlideAll();

    /**
     * 删除幻灯片
     * @param id
     * @return
     */
    Response delete(Integer id);

    /**
     * 更新幻灯片
     * @param slide
     * @return
     */
    Response update(Slide slide);

    /**
     * 排序上升
     * @param id
     * @param sort
     * @return
     */
    Response updateSortUp(Integer id, Integer sort);

    /**
     * 排序下降
     * @param id
     * @param sort
     * @return
     */
    Response updateSortNext(Integer id, Integer sort);
}
