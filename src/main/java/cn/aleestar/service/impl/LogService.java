package cn.aleestar.service.impl;

import cn.aleestar.entity.Log;
import cn.aleestar.entity.User;
import cn.aleestar.intefaces.LogsRecord;
import cn.aleestar.mapper.LogMapper;
import cn.aleestar.service.ILogService;
import cn.aleestar.utils.IpUtils;
import cn.aleestar.utils.SnowFlakeUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class LogService extends ServiceImpl<LogMapper, Log> implements ILogService {

    @Autowired
    private LogMapper logMapper;
    @Autowired
    private UserService userService;

    //用户操作日志记录
    @Override
    public void insert(String type, String content, String ip) {
        Date now = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(now);
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        //获取昨天同一时刻
        Date yesterDay = calendar.getTime();

        LambdaQueryWrapper<Log> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Log::getType, type);
        lambdaQueryWrapper.eq(Log::getContent, content);
        lambdaQueryWrapper.eq(Log::getUserIp, ip);
        lambdaQueryWrapper.gt(Log::getTime, yesterDay);
        if(logMapper.selectCount(lambdaQueryWrapper) <= 0){
            User user = userService.findByIp(ip);
            Log log = new Log();
            log.setId(String.valueOf(SnowFlakeUtils.nextId()))
               .setUserId(user.getId())
               .setUsername(user.getUsername())
               .setUserIp(ip)
               .setType(type)
               .setContent(content)
               .setTime(now);
            logMapper.insert(log);
        }
    }

}
