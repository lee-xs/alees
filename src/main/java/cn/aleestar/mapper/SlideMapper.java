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

    @Select("SELECT * FROM x_slide ORDER BY sort")
    List<Slide> findSlideAll();

    @Select("SELECT sort FROM x_slide ORDER BY sort DESC limit 1")
    Integer findLastSort();

    @Select("SELECT id, sort FROM x_slide WHERE sort < #{sort} ORDER BY sort DESC limit 1")
    Slide findUpSort(Integer sort);

    @Select("SELECT id, sort FROM x_slide WHERE sort > #{sort} ORDER BY sort limit 1")
    Slide findNextSort(Integer sort);

    @Update("UPDATE x_slide SET sort = #{sort} WHERE id = #{id}")
    void updateSort(@Param("id") Integer id, @Param("sort") Integer sort);

}
