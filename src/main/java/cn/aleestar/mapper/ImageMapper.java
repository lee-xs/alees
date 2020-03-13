package cn.aleestar.mapper;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Image;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ImageMapper extends BaseMapper<Image> {

    @Select("SELECT * FROM x_image WHERE path = #{path}")
    Image findImageByPath(String path);

    @Select("SELECT * FROM x_image")
    Response findAll();

    @Select("SELECT * FROM x_image")
    List<Image> findPage(Page<Image> page);
}
