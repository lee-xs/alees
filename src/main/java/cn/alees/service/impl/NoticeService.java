package cn.alees.service.impl;

import cn.alees.entity.Notice;
import cn.alees.mapper.NoticeMapper;
import cn.alees.service.INoticeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class NoticeService extends ServiceImpl<NoticeMapper, Notice> implements INoticeService {

}
