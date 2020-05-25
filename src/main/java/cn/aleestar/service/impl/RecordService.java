package cn.aleestar.service.impl;

import cn.aleestar.entity.Record;
import cn.aleestar.mapper.RecordMapper;
import cn.aleestar.service.IRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecordService implements IRecordService {

    @Autowired
    private RecordMapper recordMapper;

    @Override
    public boolean findExist(Integer articleId, Integer userId) {
        return recordMapper.findExist(articleId, userId) >= 1;
    }

    @Override
    public void add(Record record) {
        recordMapper.insert(record);
    }

    @Override
    public boolean findPraised(Integer articleId, Integer userId) {
        return recordMapper.findPraised(userId, articleId) == 1;
    }

    @Override
    public void updatePraised(Integer articleId, Integer userId) {
        recordMapper.updatePraised(articleId, userId);
    }

    @Override
    public Integer findPraisedCount(Integer id) {
        return recordMapper.findPraisedCount(id);
    }

    @Override
    public Integer findCount() {
        return recordMapper.findCount();
    }

}
