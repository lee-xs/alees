package cn.aleestar.service;

import cn.aleestar.entity.User;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface IUserService {

    void save(User user);

    void update(User user);

    User findByIp(String ip);

    Integer findCount();

    Page<User> page(Integer pageCode, Integer pageSize);

    User findById(Integer userId);
}
