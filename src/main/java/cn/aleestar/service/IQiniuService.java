package cn.aleestar.service;

import cn.aleestar.entity.Image;
import com.qiniu.common.QiniuException;

import java.io.InputStream;

public interface IQiniuService {

    Image upload(InputStream file, String fileName) throws QiniuException;

    boolean delete(String key) throws QiniuException;
}
