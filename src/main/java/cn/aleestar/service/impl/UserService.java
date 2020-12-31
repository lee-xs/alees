package cn.aleestar.service.impl;

import cn.aleestar.dto.Response;
import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.entity.User;
import cn.aleestar.mapper.UserMapper;
import cn.aleestar.service.IUserService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService extends ServiceImpl<UserMapper, User> implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findByIp(String ip) {
        return wrapperGet("ip", ip);
    }

    @Override
    public User findByUsername(String username) {
        return wrapperGet("username", username);
    }

    private User wrapperGet(String key, String value){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq(key, value);
        return userMapper.selectOne(queryWrapper);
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