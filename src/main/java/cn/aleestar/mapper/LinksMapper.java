package cn.aleestar.mapper;

import cn.aleestar.entity.Links;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface LinksMapper extends BaseMapper<Links> {

    @Update("UPDATE x_links SET state = #{state} WHERE id =#{id}")
    Integer updateState(Integer id, Integer state);

    @Select("SELECT * FROM x_links WHERE state = 1")
    List<Links> findAll();
}
