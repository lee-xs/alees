package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Tag;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface ITagService {

    Response save(String name);

    Response delete(Integer... ids);

    Response update(Tag tag);

    void addCount(String name);

    void subCount(String name);

    Tag findByName(String tagName);

    List<Tag> findAll();

    Page<Tag> findPage(Integer pageCode, Integer pageSize);
}
