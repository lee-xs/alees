package cn.alees.mapper;

import cn.alees.entity.PostsTag;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PostsTagMapper extends BaseMapper<PostsTag> {

}
