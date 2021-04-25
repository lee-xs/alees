package cn.alees.mapper;

import cn.alees.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT distinct email FROM alees_user WHERE subscribe = 1")
    String[] findEmailArrBySubscribe();

    @Update("UPDATE alees_user SET subscribe = 1, email = #{email} WHERE ip = #{ip}")
    Integer updateSubscribe(@Param("ip") String ip, @Param("email") String email);

    @Select("SELECT COUNT(1) FROM alees_user WHERE ip = #{ip} AND subscribe = 1")
    boolean findSubscribe(String ip);
}
