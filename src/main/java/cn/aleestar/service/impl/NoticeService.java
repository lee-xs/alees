package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Notice;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.NoticeMapper;
import cn.aleestar.service.INoticeService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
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

    @Override
    public Page<Notice> findPage(Integer pageCode, Integer pageSize) {
        Page<Notice> page = new Page<>(pageCode, pageSize);
        page.setRecords(noticeMapper.findPage(page));

        return page;
    }

    @Override
    @CacheEvict(value = CacheConst.NOTICE, allEntries = true, beforeInvocation = true)
    public Response save(Notice notice) {
        return Response.info(ResponseEnum.OK, noticeMapper.insert(notice));
    }

    @Override
    @CacheEvict(value = CacheConst.NOTICE, allEntries = true, beforeInvocation = true)
    public Response delete(Integer id) {
        return Response.info(ResponseEnum.OK, noticeMapper.deleteById(id));
    }

    @Override
    @CacheEvict(value = CacheConst.NOTICE, allEntries = true, beforeInvocation = true)
    public Response update(Notice notice) {
        return Response.info(ResponseEnum.OK, noticeMapper.updateById(notice));
    }

    @Override
    @CacheEvict(value = CacheConst.NOTICE, allEntries = true, beforeInvocation = true)
    public Response updateState(Integer id, Integer state) {
        noticeMapper.updateState(id, state);
        return Response.info(ResponseEnum.OK);
    }
}
