package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "aleestar_record")
public class Record {

    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    //用户id
    private String userId;
    //文章id
    private String postsId;
    //点赞过
    private Integer praised;
    //访问过
    private Integer seen;

}
