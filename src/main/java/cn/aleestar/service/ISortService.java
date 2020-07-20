package cn.aleestar.service;

import cn.aleestar.dto.Response;

public interface ISortService {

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
