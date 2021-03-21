package cn.alees.service.impl;

import cn.alees.entity.Image;
import cn.alees.mapper.ImageMapper;
import cn.alees.service.IImageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ImageService extends ServiceImpl<ImageMapper, Image> implements IImageService {


}
