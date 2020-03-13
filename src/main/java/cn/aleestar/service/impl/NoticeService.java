package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.entity.Notice;
import cn.aleestar.mapper.NoticeMapper;
import cn.aleestar.service.INoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeService implements INoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    @Cacheable(value = CacheConst.NOTICE)
    public List<Notice> findByState() {
        return noticeMapper.findByState();
    }
}
