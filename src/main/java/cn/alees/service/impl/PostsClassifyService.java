package cn.alees.service.impl;

import cn.alees.entity.PostsClassify;
import cn.alees.mapper.PostsClassifyMapper;
import cn.alees.service.IPostsClassifyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PostsClassifyService extends ServiceImpl<PostsClassifyMapper, PostsClassify> implements IPostsClassifyService {
}
