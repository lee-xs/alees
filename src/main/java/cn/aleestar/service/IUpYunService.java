package cn.aleestar.service;

import cn.aleestar.entity.Image;
import org.springframework.web.multipart.MultipartFile;



public interface IUpYunService {

    Image upload(MultipartFile file);

    boolean delete(String key);

}
