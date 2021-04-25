package cn.alees.mapper;

import cn.alees.entity.Links;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface LinksMapper extends BaseMapper<Links> {

    @Select("SELECT id, sort FROM alees_links WHERE sort < #{sort} ORDER BY sort DESC limit 1")
    Links getUp(Integer sort);

    @Select("SELECT id, sort FROM alees_links WHERE sort > #{sort} ORDER BY sort limit 1")
    Links getNext(Integer sort);

    @Update("UPDATE alees_links SET sort = #{sort} WHERE id = #{id}")
    void updateSort(@Param("id") String id, @Param("sort") Integer sort);

}
