package cn.aleestar.mapper;

import cn.aleestar.entity.Menu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface MenuMapper extends BaseMapper<Menu> {

    @Select("SELECT * FROM x_menu WHERE state = 1 ORDER BY weight")
    List<Menu> findAll();

    @Select("SELECT * FROM x_menu ORDER BY weight")
    List<Menu> findPage(Page<Menu> page);

    @Update("UPDATE x_menu SET state = #{state} WHERE id =#{id}")
    void updateState(Integer id, Integer state);
}
