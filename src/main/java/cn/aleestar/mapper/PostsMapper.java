package cn.aleestar.mapper;

import cn.aleestar.entity.Posts;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface PostsMapper extends BaseMapper<Posts> {

    //查询文章的上一篇文章
    @Select("SELECT id, title, publish_time FROM aleestar_posts WHERE status = 1 AND id < #{id} ORDER BY id DESC limit 1")
    Posts findPrevious(String id);

    //查询当前文章的下一篇文章
    @Select("SELECT id, title, publish_time FROM aleestar_posts WHERE status = 1 AND id > #{id} ORDER BY id limit 1")
    Posts findNext(String id);

    //根据分类查询文章分页
    List<Posts> findPageByClassify(String name, Page<Posts> page);

    //根据标签查询文章分页
    List<Posts> findPageByTag(String name, Page<Posts> page);

    //按年月查询所有日期
    @Select("SELECT DISTINCT DATE_FORMAT(publish_time,'%Y-%m') FROM aleestar_posts ORDER BY DATE_FORMAT(publish_time,'%Y-%m') DESC")
    List<String> dateList();

    //按年月查询文章列表
    @Select("SELECT * FROM aleestar_posts WHERE status = 1 AND publish_time LIKE CONCAT('%',#{time},'%') ORDER BY publish_time DESC")
    List<Posts> findByDate(String time);

}
