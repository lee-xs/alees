package cn.aleestar.service;

import cn.aleestar.entity.Log;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface ILogService {

    void saveOrUpdate(String title, String content);

    List<Log> findByUserId();

    Log findByUserIdAndLike();

    Log findByUserIdAndView(String content);

    Integer findCount();

    Page<Log> findPage(Integer pageCode, Integer pageSize);
}
