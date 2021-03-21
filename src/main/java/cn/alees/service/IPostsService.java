package cn.alees.service;

import cn.alees.dto.Response;
import cn.alees.entity.Posts;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface IPostsService extends IService<Posts> {

    //新增文章
    Response insert(Posts posts);

    //删除文章
    Response delete(List<String> ids);

    //更新文章
    Response update(Posts posts);

}
