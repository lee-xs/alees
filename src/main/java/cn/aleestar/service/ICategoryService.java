package cn.aleestar.service;


import cn.aleestar.dto.Response;
import cn.aleestar.entity.Article;
import cn.aleestar.entity.Category;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

public interface ICategoryService {

    /**
     * 增加分类
     * @param name
     */
    Response save(String name);

    /**
     * 删除分类
     * @param ids
     * @return
     */
    Response delete(Integer... ids);

    /**
     * 更新分类
     * @param category
     * @return
     */
    Response update(Category category);

    /**
     * 增加分类文章的数量
     * @param name
     */
    void addCount(String name);

    /**
     * 减少分类文章的数量
     * @param name
     */
    void subCount(String name);

    /**
     * 查询所有分类
     * @return
     */
    List<Category> findAll();

    /**
     * 根据分类名查询分类信息
     * @param name
     * @return
     */
    Category findByName(String name);

    /**
     * 分页
     * @param pageCode
     * @param pageSize
     * @return
     */
    Page<Category> findPage(Integer pageCode, Integer pageSize);
}
