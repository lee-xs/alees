package cn.aleestar.web.api;

import cn.aleestar.dto.Response;
import cn.aleestar.dto.UploadConst;
import cn.aleestar.entity.Image;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.QiniuService;
import cn.aleestar.service.impl.UpYunService;
import cn.aleestar.utils.CheckUtils;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/admin")
public class ApiController {

    @Value("${baiduApiUrl}")
    private String baiduApiUrl;

    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private QiniuService qiniuService;
    @Autowired
    private UpYunService upYunService;

    @ApiOperation("主动推送链接到百度")
    @PostMapping("/baidu")
    public Response baiduInclude(@RequestParam("url") String url){
        HttpHeaders headers = new HttpHeaders();
        headers.add("Host", "data.zz.baidu.com");
        headers.add("User-Agent", "curl/7.12.1");
        headers.add("Content-Length", "83");
        headers.add("Content-Type", "text/plain");
        HttpEntity<String> entity = new HttpEntity<>(url, headers);
        String result = restTemplate.postForObject(baiduApiUrl, entity, String.class);
        return Response.info(ResponseEnum.OK, result);
    }

    @ApiOperation("上传文件，图片")
    @PostMapping("/upload")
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

    /**
     * 当前方法为接收前台定时请求，无实际操作
     * 主要目的为实时过期退出登录
     * @return
     */
    @ApiOperation("定时请求，验证登录过期")
    @GetMapping("/isLogin")
    public Response timer(){
        return Response.ok();
    }

    @ApiOperation("清空redis缓存")
    @GetMapping("/redis")
    @CacheEvict(value = "*", allEntries = true, beforeInvocation = true)
    public Response removeAll(){
        return Response.info(ResponseEnum.OK);
    }

}
