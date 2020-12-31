package cn.aleestar.mapper;

import cn.aleestar.entity.Slide;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface SlideMapper extends BaseMapper<Slide> {

    @Select("SELECT id, sort FROM aleestar_slide WHERE sort < #{sort} ORDER BY sort DESC limit 1")
    Slide getUp(Integer sort);

    @Select("SELECT id, sort FROM aleestar_slide WHERE sort > #{sort} ORDER BY sort limit 1")
    Slide getNext(Integer sort);

    @Update("UPDATE aleestar_slide SET sort = #{sort} WHERE id = #{id}")
    void updateSort(@Param("id") String id, @Param("sort") Integer sort);

}
