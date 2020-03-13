package cn.aleestar.mapper;

import cn.aleestar.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT * FROM x_user WHERE ip = #{ip}")
    User findByIp(String ip);

    @Select("SELECT COUNT(*) FROM x_user")
    Integer findCount();

    @Select("SELECT * FROM x_user ORDER BY last_visit_time DESC")
    List<User> findPage(Page<User> page);
}
