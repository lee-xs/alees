package cn.alees.service;

import cn.alees.entity.Image;
import org.springframework.web.multipart.MultipartFile;



public interface IUpYunService {

    Image upload(MultipartFile file);

    boolean delete(String key);

}
