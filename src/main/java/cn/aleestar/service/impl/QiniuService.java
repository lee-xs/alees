package cn.aleestar.service.impl;

import cn.aleestar.config.QiniuProperties;
import cn.aleestar.dto.UploadConst;
import cn.aleestar.entity.Image;
import cn.aleestar.service.IQiniuService;
import cn.aleestar.utils.CommonUtils;
import cn.aleestar.utils.SnowFlakeUtils;
import com.alibaba.fastjson.JSON;
import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import com.qiniu.storage.BucketManager;
import com.qiniu.storage.UploadManager;
import com.qiniu.storage.model.DefaultPutRet;
import com.qiniu.util.Auth;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Date;

@Slf4j
@Service
public class QiniuService implements IQiniuService {

    @Autowired
    private Auth auth;

    @Autowired
    private QiniuProperties qiniuProperties;

    @Autowired
    private UploadManager uploadManager;

    @Autowired
    private BucketManager bucketManager;

    @Autowired
    private ImageService imageService;

    /**
     * 以流的形式上传文件
     * @param file 文件流
     * @param fileName 文件名
     * @return
     */
    @Override
    public Image upload(InputStream file, String fileName) throws QiniuException {
        fileName = CommonUtils.format(fileName);
        //默认不指定key的情况下，以文件内容的hash值作为文件名
        Response response = uploadManager.put(file, fileName, uploadToken(), null, null);
        int retry = 0;
        while(response.needRetry() && retry < 5){
            response = uploadManager.put(file, fileName, uploadToken(), null, null);
            retry++;
        }
        //解析结果
        DefaultPutRet putRet = JSON.parseObject(response.bodyString(), DefaultPutRet.class);
        String path = putRet.key;
        String url = qiniuProperties.getPath() + "/" + path;
        log.warn("上传的文件路径：" + url);

        //向数据库中添加图片路径
        Image image = new Image();
        image.setId(String.valueOf(SnowFlakeUtils.nextId()));
        image.setUrl(url);
        image.setPath(path);
        image.setSign(UploadConst.QINIU);
        image.setUploadTime(new Date());
        imageService.save(image);
        return image;
    }

    /**
     * 删除七牛云上的文件
     * @param key
     * @return
     * @throws QiniuException
     */
    @Override
    public boolean delete(String key) throws QiniuException {
        Response response = bucketManager.delete(qiniuProperties.getBucket(), key);
        int retry = 0;
        while(response.needRetry() && retry < 5){
            response = bucketManager.delete(qiniuProperties.getBucket(), key);
            retry++;
        }
        return response.statusCode == HttpStatus.OK.value();
    }

    /**
     * 获取上传凭证
     * @return
     */
    private String uploadToken(){
        return auth.uploadToken(qiniuProperties.getBucket(), null, 3600, null);
    }


}
