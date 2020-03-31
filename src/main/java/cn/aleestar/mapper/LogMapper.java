package cn.aleestar.mapper;

import cn.aleestar.entity.Log;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper extends BaseMapper<Log> {

    @Select("SELECT * FROM x_log WHERE user_id = #{userId}")
    List<Log> findByUserId(Integer userId);

    @Select("SELECT * FROM x_log WHERE user_id = #{userId} AND content = #{content}")
    Log findByUserIdAndView(Integer userId, String content);

    @Select("SELECT * FROM x_log WHERE user_id = #{userId) AND title = #{title}")
    Log findByUserIdAndLike(Integer userId, String title);

    @Select("SELECT COUNT(*) FROM x_log")
    Integer findCount();

    @Select("SELECT * FROM x_log ORDER BY id DESC")
    List<Log> findPage(Page<Log> page);
}
