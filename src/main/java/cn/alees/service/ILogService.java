package cn.alees.service;

import cn.alees.entity.Log;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

public interface ILogService extends IService<Log> {

    void insert(String title, String content, String ip);

}
