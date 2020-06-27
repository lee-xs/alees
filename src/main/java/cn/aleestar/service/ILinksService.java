package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Links;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface ILinksService {

    Response save(Links links);

    Response updateState(Integer id, Integer state);

    Response delete(Integer... ids);

    List<Links> findAll();

    Page<Links> findPage(Integer pageCode, Integer pageSize);

    Response update(Links links);

    Response add(Links links);

    Integer findCount();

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
