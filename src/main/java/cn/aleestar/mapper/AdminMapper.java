package cn.aleestar.mapper;

import cn.aleestar.entity.Admin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper extends BaseMapper<Admin> {

    @Select("SELECT * FROM x_admin WHERE username=#{username}")
    Admin findAdminByUsername(String username);

    @Select("SELECT * FROM x_admin WHERE id = 1")
    Admin findOne();

}
