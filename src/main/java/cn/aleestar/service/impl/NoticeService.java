package cn.aleestar.service.impl;

import cn.aleestar.entity.Notice;
import cn.aleestar.mapper.NoticeMapper;
import cn.aleestar.service.INoticeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class NoticeService extends ServiceImpl<NoticeMapper, Notice> implements INoticeService {

}
