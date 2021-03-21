package cn.alees.service.impl;

import cn.alees.entity.Record;
import cn.alees.mapper.RecordMapper;
import cn.alees.service.IRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class RecordService extends ServiceImpl<RecordMapper, Record> implements IRecordService {

}
