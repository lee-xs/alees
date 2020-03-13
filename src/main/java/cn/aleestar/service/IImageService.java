package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Image;
import com.qiniu.common.QiniuException;

public interface IImageService {

    void save(Image image);

    Response delete(Integer id) throws QiniuException;

    Image findImageByPath(String path);

    Response findAll();

    Response findPage(Integer pageCode, Integer pageSize);
}
