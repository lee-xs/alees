package cn.aleestar.service.impl;

import cn.aleestar.entity.Log;
import cn.aleestar.entity.User;
import cn.aleestar.intefaces.LogsRecord;
import cn.aleestar.mapper.LogMapper;
import cn.aleestar.service.ILogService;
import cn.aleestar.utils.IpUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;

@Service
public class LogService implements ILogService {

    @Autowired
    private LogMapper logMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private HttpServletRequest request;

    /**
     * 用户操作日志记录
     * @param content
     */
    @Override
    public void save(String title, String content) {
//        Log log = findByUserIdAndView(content);
//        if(log != null){
//            log.setTime(new Date());
//            logMapper.updateById(log);
//            return;
//        }

        String ip = request.getHeader("ipAddress");
        User user = userService.findByIp(ip);

        Log log = new Log();
        log.setUserId(user.getId())
           .setUsername(user.getUsername())
           .setUserIp(ip)
           .setTitle(title)
           .setContent(content)
           .setTime(new Date());
        logMapper.insert(log);
    }

    /**
     * 根据用户用户id查看
     * @return
     */
//    @Override
//    public List<Log> findByUserId() {
//        return logMapper.findByUserId(getUser());
//    }

//    @Override
//    public Log findByUserIdAndLike() {
//        return logMapper.findByUserIdAndLike(getUser(), LogsRecord.LIKE);
//    }

//    @Override
//    public Log findByUserIdAndView(String content) {
//        return logMapper.findByUserIdAndView(getUser(), content);
//    }

    /**
     * 日志总量 = 访问量
     * @return
     */
//    @Override
//    public Integer findCount() {
//        return logMapper.findCount();
//    }

    @Override
    public Page<Log> findPage(Integer pageCode, Integer pageSize) {
        Page<Log> page = new Page<>(pageCode, pageSize);
        page.setRecords(logMapper.findPage(page));

        page.getRecords().forEach((log) -> {
            log.setUser(userService.findById(log.getUserId()));
        });
        return page;
    }

    /**
     * 访问用户的ID
     * @return
     */
    private Integer getUser(){
        String ip = request.getHeader("ipAddress");
        return userService.findByIp(ip).getId();
    }
}
