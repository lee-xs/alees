package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.User;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

public interface IUserService extends IService<User> {

    User findByIp(String ip);

    //根据用户名查询用户信息
    User findByUsername(String username);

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
