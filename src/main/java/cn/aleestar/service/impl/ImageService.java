package cn.aleestar.service.impl;

import cn.aleestar.entity.Image;
import cn.aleestar.mapper.ImageMapper;
import cn.aleestar.service.IImageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ImageService extends ServiceImpl<ImageMapper, Image> implements IImageService {


}
