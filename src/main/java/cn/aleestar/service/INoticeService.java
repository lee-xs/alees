package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Notice;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface INoticeService {

    List<Notice> findByState();

    Page<Notice> findPage(Integer pageCode, Integer pageSize);

    Response save(Notice notice);

    Response delete(Integer id);

    Response update(Notice notice);

    Response updateState(Integer id, Integer state);
}
