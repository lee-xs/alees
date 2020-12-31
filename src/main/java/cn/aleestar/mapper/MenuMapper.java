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

    @Select("SELECT id, sort FROM aleestar_menu WHERE sort < #{sort} ORDER BY sort DESC limit 1")
    Menu getUp(Integer sort);

    @Select("SELECT id, sort FROM aleestar_menu WHERE sort > #{sort} ORDER BY sort limit 1")
    Menu getNext(Integer sort);

    @Update("UPDATE aleestar_menu SET sort = #{sort} WHERE id = #{id}")
    void updateSort(@Param("id") String id, @Param("sort") Integer sort);

}
