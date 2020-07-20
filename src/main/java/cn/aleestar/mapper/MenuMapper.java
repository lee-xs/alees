package cn.aleestar.mapper;

import cn.aleestar.entity.Menu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface MenuMapper extends BaseMapper<Menu>{

    @Select("SELECT * FROM x_menu WHERE state = 1 ORDER BY sort")
    List<Menu> findAll();

    @Select("SELECT * FROM x_menu ORDER BY sort")
    List<Menu> findPage(Page<Menu> page);

    @Select("SELECT MAX(sort) FROM x_menu")
    Integer findLastSort();

    @Update("UPDATE x_menu SET state = #{state} WHERE id =#{id}")
    void updateState(Integer id, Integer state);

    @Select("SELECT id, sort FROM x_menu WHERE sort < #{sort} ORDER BY sort DESC limit 1")
    Menu findUpSort(Integer sort);

    @Select("SELECT id, sort FROM x_menu WHERE sort > #{sort} ORDER BY sort limit 1")
    Menu findNextSort(Integer sort);

    @Update("UPDATE x_menu SET sort = #{sort} WHERE id = #{id}")
    void updateSort(@Param("id") Integer id, @Param("sort") Integer sort);

}
