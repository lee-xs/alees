package cn.alees.service.impl;

import cn.alees.entity.Classify;
import cn.alees.mapper.ClassifyMapper;
import cn.alees.service.IClassifyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ClassifyService extends ServiceImpl<ClassifyMapper, Classify> implements IClassifyService {

}
