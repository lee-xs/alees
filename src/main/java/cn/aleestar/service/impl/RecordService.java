package cn.aleestar.service.impl;

import cn.aleestar.entity.Record;
import cn.aleestar.mapper.RecordMapper;
import cn.aleestar.service.IRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class RecordService extends ServiceImpl<RecordMapper, Record> implements IRecordService {

}
