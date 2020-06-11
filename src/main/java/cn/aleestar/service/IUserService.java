package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.User;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface IUserService {

    void save(User user);

    void update(User user);

    User findByIp(String ip);

    Integer findCount();

    Page<User> page(Integer pageCode, Integer pageSize);

    User findById(Integer userId);

    /**
     * 查询所有订阅者的邮箱
     * @return
     */
    String[] findEmailArrBySubscribe();

    /**
     * 更新订阅状态
     * @param ip
     * @param email
     * @return
     */
    Response updateSubscribe(String ip, String email);
}
