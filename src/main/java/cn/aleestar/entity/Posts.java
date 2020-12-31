package cn.aleestar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
@Accessors(chain = true)
@TableName(value = "aleestar_posts")
public class Posts implements Serializable {

    private static final long serialVersionUID = -5971982424851153421L;
    //文章编号
    @TableId(type = IdType.ID_WORKER_STR)
    private String id;
    //文章标题
    private String title;
    //作者
    private String author;
    //封面图片
    private String cover;
    //内容-Markdown
    private String content;
    //内容-html格式
    private String html;
    //文章路径
    private String url;
    //文章摘要
    private String summary;
    //状态 (0草稿箱 1已发布 2回收站)
    private String status;
    //浏览量
    private Integer views;
    //点赞喜欢量
    private Integer likes;
    //评论数量
    private Integer comments;
    //文章来源(原创1 转载2 翻译3)
    private Integer source;
    //是否允许评论（允许1，禁止0）
    private Integer allowComment = 1;
    //置顶默认0不置顶 1置顶
    private Integer isTop;
    //字符数
    private Integer charecter;
    //发布时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date publishTime;
    //上次修改时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date editTime;
    //创建时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    //文章所属分类
    @TableField(exist = false)
    private String classify;
    //文章所属标签
    @TableField(exist = false)
    private String[] tag;

}
