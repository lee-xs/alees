package cn.aleestar.web.api;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Image;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.QiniuService;
import cn.aleestar.utils.CheckUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/qiniu")
public class QiniuController {

    @Autowired
    private QiniuService qiniuService;

    @PostMapping("/upload")
    public Response upload(@RequestParam("file") MultipartFile file) throws IOException {
        Image image = qiniuService.upload(file.getInputStream(), file.getOriginalFilename());
        if(CheckUtils.isNullStr(image.getUrl())){
            return Response.info(ResponseEnum.UPLOAD_ERR);
        }
        return Response.info(ResponseEnum.UPLOAD_OK, image);
    }

}
