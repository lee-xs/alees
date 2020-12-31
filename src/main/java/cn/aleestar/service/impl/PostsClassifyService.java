package cn.aleestar.service.impl;

import cn.aleestar.entity.PostsClassify;
import cn.aleestar.mapper.PostsClassifyMapper;
import cn.aleestar.service.IPostsClassifyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PostsClassifyService extends ServiceImpl<PostsClassifyMapper, PostsClassify> implements IPostsClassifyService {
}
