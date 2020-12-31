package cn.aleestar.service.impl;

import cn.aleestar.entity.PostsTag;
import cn.aleestar.mapper.PostsTagMapper;
import cn.aleestar.service.IPostsTagService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PostsTagService extends ServiceImpl<PostsTagMapper, PostsTag> implements IPostsTagService {
}

