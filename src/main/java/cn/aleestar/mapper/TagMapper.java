package cn.aleestar.mapper;

import cn.aleestar.entity.Tag;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface TagMapper extends BaseMapper<Tag> {

    @Update("UPDATE x_tag SET count=(count + 1) WHERE name = #{name}")
    void addCount(String name);

    @Update("UPDATE x_tag SET count=(count - 1) WHERE name = #{name}")
    void subCount(String name);

    @Select("SELECT * FROM x_tag WHERE name = #{name}")
    Tag findByName(String name);

    @Select("SELECT * FROM x_tag ORDER BY count DESC")
    List<Tag> findAll();

    @Select("SELECT * FROM x_tag")
    List<Tag> findPage(Page<Tag> page);
}
