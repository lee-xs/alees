package cn.aleestar.mapper;

import cn.aleestar.entity.Notice;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface NoticeMapper extends BaseMapper<Notice> {

    @Select("SELECT * FROM x_notice WHERE state = 1")
    List<Notice> findByState();

    @Select("SELECT * FROM x_notice")
    List<Notice> findPage(Page<Notice> page);

    @Update("UPDATE x_notice SET state = #{state} WHERE id = #{id}")
    void updateState(Integer id, Integer state);
}
