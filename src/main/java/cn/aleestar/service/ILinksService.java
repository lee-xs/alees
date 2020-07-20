package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Links;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface ILinksService extends ISortService{

    Response save(Links links);

    Response updateState(Integer id, Integer state);

    Response delete(Integer... ids);

    List<Links> findAll();

    Page<Links> findPage(Integer pageCode, Integer pageSize);

    Response update(Links links);

    Response add(Links links);

    Integer findCount();

}
