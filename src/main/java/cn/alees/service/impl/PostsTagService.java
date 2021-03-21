package cn.alees.service.impl;

import cn.alees.entity.PostsTag;
import cn.alees.mapper.PostsTagMapper;
import cn.alees.service.IPostsTagService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PostsTagService extends ServiceImpl<PostsTagMapper, PostsTag> implements IPostsTagService {
}

