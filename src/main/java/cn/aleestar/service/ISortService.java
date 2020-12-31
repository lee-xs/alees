package cn.aleestar.service;

import cn.aleestar.dto.Response;

public interface ISortService<T> {

    //排序上升
    Response updateSortUp(T t);

    //排序下降
    Response updateSortNext(T t);

}
