package cn.aleestar.mapper;

import cn.aleestar.entity.Links;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface LinksMapper extends BaseMapper<Links> {

    @Update("UPDATE x_links SET state = #{state} WHERE id =#{id}")
    Integer updateState(Integer id, Integer state);

    @Select("SELECT * FROM x_links WHERE state = 1 ORDER BY sort")
    List<Links> findAll();

    @Select("SELECT * FROM x_links ORDER BY sort")
    List<Links> findPage(Page<Links> page);

    @Select("SELECT COUNT(*) FROM x_links WHERE state = 1")
    Integer findCount();

    @Select("SELECT COUNT(1) FROM x_links WHERE sort = #{sort}")
    boolean findSortExists(Integer sort);

    @Select("SELECT MAX(sort) FROM x_links")
    Integer findLastSort();

    @Select("SELECT id, sort FROM x_links WHERE sort < #{sort} ORDER BY sort DESC limit 1")
    Links findUpSort(Integer sort);

    @Select("SELECT id, sort FROM x_links WHERE sort > #{sort} ORDER BY sort limit 1")
    Links findNextSort(Integer sort);

    @Update("UPDATE x_links SET sort = #{sort} WHERE id = #{id}")
    void updateSort(Integer id, Integer sort);
}
