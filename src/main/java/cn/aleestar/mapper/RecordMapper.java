package cn.aleestar.mapper;

import cn.aleestar.entity.Record;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface RecordMapper extends BaseMapper<Record> {

    @Select("SELECT COUNT(id) FROM x_record WHERE article_id = #{articleId} AND user_id = #{userId}")
    Integer findExist(@Param("articleId") Integer articleId, @Param("userId") Integer userId);

    @Select("SELECT praised FROM x_record WHERE article_id = #{articleId} AND user_id = #{userId}")
    Integer findPraised(Integer userId, Integer articleId);

    @Update("UPDATE x_record SET praised = 1 WHERE article_id = #{articleId} AND user_id = #{userId}")
    void updatePraised(@Param("articleId") Integer articleId, @Param("userId") Integer userId);

    @Select("SELECT COUNT(id) FROM x_record WHERE praised = 1 AND article_id = #{articleId}")
    Integer findPraisedCount(Integer articleId);

    @Select("SELECT COUNT(id) FROM x_record")
    Integer findCount();
}
