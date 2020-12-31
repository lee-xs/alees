package cn.aleestar.service.impl;

import cn.aleestar.entity.Classify;
import cn.aleestar.mapper.ClassifyMapper;
import cn.aleestar.service.IClassifyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ClassifyService extends ServiceImpl<ClassifyMapper, Classify> implements IClassifyService {

}
