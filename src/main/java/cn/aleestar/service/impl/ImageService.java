package cn.aleestar.service.impl;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Image;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.ImageMapper;
import cn.aleestar.service.IImageService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qiniu.common.QiniuException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ImageService implements IImageService {

    @Autowired
    private ImageMapper imageMapper;

    @Autowired
    private QiniuService qiniuService;

    @Override
    public void save(Image image) {
        imageMapper.insert(image);
    }

    /**
     * 删除数据库图片 并删除七牛云图片
     * @param id
     * @return
     */
    @Override
    public Response delete(Integer id)  {
        Image image = imageMapper.selectById(id);
        if(imageMapper.deleteById(id) == 1){
            try{
                if(qiniuService.delete(image.getPath())){
                    return Response.info(ResponseEnum.ERR);
                }
            }catch (QiniuException e){
                return Response.info(ResponseEnum.SYSTEM_UNKNOWN_ERROR);
            }
        }
        return Response.info(ResponseEnum.DELETE_ERR);
    }

    @Override
    public Image findImageByPath(String path) {
        return imageMapper.findImageByPath(path);
    }

    @Override
    public Response findAll() {
        return Response.info(ResponseEnum.OK, imageMapper.findAll());
    }

    @Override
    public Response findPage(Integer pageCode, Integer pageSize) {
        Page<Image> page = new Page<>(pageCode, pageSize);
        page.setRecords(imageMapper.findPage(page));
        return Response.info(ResponseEnum.OK, page);
    }

}
