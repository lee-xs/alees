package cn.aleestar.service;

import cn.aleestar.entity.Log;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface ILogService extends IService<Log> {

    void insert(String title, String content, String ip);

}
