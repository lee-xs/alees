package cn.aleestar.mapper;

import cn.aleestar.entity.Article;
import cn.aleestar.entity.Category;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

    @Update("UPDATE x_category SET count=(count + 1) WHERE name = #{name}")
    void addCount(String name);

    @Update("UPDATE x_category SET count=(count - 1) WHERE name = #{name}")
    void subCount(String name);

    @Select("SELECT * FROM x_category WHERE name = #{name}")
    Category findByName(String name);

    @Select("SELECT * FROM x_category")
    List<Category> findAll();

    @Select("SELECT * FROM x_category")
    List<Category> findPage(Page<Category> page);
}
