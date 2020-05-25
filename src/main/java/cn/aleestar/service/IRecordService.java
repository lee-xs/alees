package cn.aleestar.service;

import cn.aleestar.entity.Record;
import cn.aleestar.enums.ResponseEnum;

public interface IRecordService {

    /**
     * 查询是否已经存在查看记录
     * @param articleId
     * @param userId
     * @return
     */
    boolean findExist(Integer articleId, Integer userId);

    /**
     * 添加查看记录
     * @param record
     */
    void add(Record record);

    /**
     * 查看是否已经点赞
     * @param articleId
     * @param userId
     * @return
     */
    boolean findPraised(Integer articleId, Integer userId);

    /**
     * 点赞
     * @param articleId
     * @param userId
     */
    void updatePraised(Integer articleId, Integer userId);

    /**
     * 查询文章查看总量
     * @return
     */
    Integer findPraisedCount(Integer id);

    /**
     * 查询文章访问总量
     * @return
     */
    Integer findCount();
}
