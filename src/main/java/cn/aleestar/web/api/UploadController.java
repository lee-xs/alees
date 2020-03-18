package cn.aleestar.web.api;

import cn.aleestar.dto.Response;
import cn.aleestar.dto.UploadConst;
import cn.aleestar.entity.Image;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.QiniuService;
import cn.aleestar.service.impl.UpYunService;
import cn.aleestar.utils.CheckUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/upload")
public class UploadController {

    @Autowired
    private QiniuService qiniuService;

    @Autowired
    private UpYunService upYunService;

    @PostMapping
    public Response upload(@RequestParam("file") MultipartFile file){
        Image image = null;
        try {
            if(UploadConst.QINIU.equals(UploadConst.uploadMode)){
                image = qiniuService.upload(file.getInputStream(), file.getOriginalFilename());
            }else if(UploadConst.UPYUN.equals(UploadConst.uploadMode)){
                image = upYunService.upload(file);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if(CheckUtils.isNullStr(image.getUrl())){
            return Response.info(ResponseEnum.UPLOAD_ERR);
        }
        return Response.info(ResponseEnum.UPLOAD_OK, image);
    }

}
