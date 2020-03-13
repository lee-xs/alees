package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Links;

import java.util.List;

public interface ILinksService {

    Response save(Links links);

    Response updateState(Integer id);

    Response delete(Integer... ids);

    List<Links> findAll();
}
