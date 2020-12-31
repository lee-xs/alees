package cn.aleestar.service.impl;

import cn.aleestar.dto.UploadConst;
import cn.aleestar.entity.Image;
import cn.aleestar.intefaces.UpYunParam;
import cn.aleestar.service.IUpYunService;
import cn.aleestar.utils.CommonUtils;
import cn.aleestar.utils.SnowFlakeUtils;
import com.UpYun;
import com.upyun.UpException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;

/**
 * 又拍云图片云存储处理
 */
@Service
public class UpYunService implements IUpYunService {

    @Autowired
    private ImageService imageService;

    /**
     * 创建实例
     */
    private UpYun upYun = new UpYun(UpYunParam.upYunBucketName, UpYunParam.upYunUserName, UpYunParam.upYunPassWord);


    /**
     * 上传图片文件至upyun
     * @param file
     * @return
     */
    @Override
    public Image upload(MultipartFile file) {
        Image image = new Image();
        //格式化文件名
        String fileName = CommonUtils.format(file.getOriginalFilename());

        // 创建实例
        //UpYun upYun = new UpYun(UpYunParam.upYunBucketName, UpYunParam.upYunUserName, UpYunParam.upYunPassWord);
        // 可选属性1，是否开启 debug 模式，默认不开启
        //upYun.setDebug(false);
        // 可选属性2，超时时间，默认 30s
        //upYun.setTimeout(30);

        try {
            boolean result = upYun.writeFile("/" + fileName , file.getInputStream(), false,  null);

            if(result){
                //向数据库中添加图片路径
                image.setId(String.valueOf(SnowFlakeUtils.nextId()));
                image.setUrl(UpYunParam.upYunUrlPrefix + fileName);
                image.setPath(fileName);
                image.setSign(UploadConst.UPYUN);
                image.setUploadTime(new Date());
                imageService.save(image);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (UpException e) {
            e.printStackTrace();
        }
        return image;
    }

    /**
     * 删除upyun云存储图片文件
     * @param key
     * @return
     */
    @Override
    public boolean delete(String key) {
        boolean bool = false;
        try {
             bool = upYun.deleteFile(key, null);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (UpException e) {
            e.printStackTrace();
        }
        return bool;
    }

}
