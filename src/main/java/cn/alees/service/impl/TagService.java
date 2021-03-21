package cn.alees.service.impl;

import cn.alees.entity.Tag;
import cn.alees.mapper.TagMapper;
import cn.alees.service.ITagService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class TagService extends ServiceImpl<TagMapper, Tag> implements ITagService {

}
