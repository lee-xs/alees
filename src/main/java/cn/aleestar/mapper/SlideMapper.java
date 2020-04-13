package cn.aleestar.mapper;

import cn.aleestar.entity.Slide;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SlideMapper extends BaseMapper<Slide> {

    @Select("SELECT COUNT(1) FROM x_slide WHERE sort = #{sort}")
    boolean findSortExists(Integer sort);

    @Select("SELECT * FROM x_slide ORDER BY sort")
    List<Slide> findSlideAll();
}
