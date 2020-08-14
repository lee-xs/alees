package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.User;
import cn.aleestar.mapper.UserMapper;
import cn.aleestar.service.IUserService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class UserService implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public void save(User user) {
        userMapper.insert(user);
    }

    @Override
    public void update(User user) {
        user.setLastVisitTime(new Date());
        userMapper.updateById(user);
    }

    @Override
    public User findByIp(String ip) {
        return userMapper.findByIp(ip);
    }

    @Override
    public Integer findCount() {
        return userMapper.findCount();
    }

    @Override
    public Page<User> page(Integer pageCode, Integer pageSize) {
        Page<User> page = new Page<>(pageCode, pageSize);
        page.setRecords(userMapper.findPage(page));
        return page;
    }

    @Override
    public User findById(Integer userId) {
        return userMapper.selectById(userId);
    }

    @Override
    public String[] findEmailArrBySubscribe() {
        return userMapper.findEmailArrBySubscribe();
    }

    @Override
    public Response updateSubscribe(String ip, String email) {
        if(userMapper.findSubscribe(ip)){
            return Response.info(ResponseStatus.ERR, "您已经订阅过本网站了");
        }
        userMapper.updateSubscribe(ip, email);
        return Response.info(ResponseStatus.OK, "您已经成功订阅本网站！");
    }
}
