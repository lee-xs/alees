package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.dto.UploadConst;
import cn.aleestar.entity.Image;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.ImageService;
import cn.aleestar.service.impl.QiniuService;
import cn.aleestar.service.impl.UpYunService;
import cn.aleestar.web.BaseController;
import com.qiniu.common.QiniuException;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/image")
public class ImageController extends BaseController {

    @Autowired
    private ImageService imageService;
    @Autowired
    private QiniuService qiniuService;
    @Autowired
    private UpYunService upYunService;

    @ApiOperation("删除图片")
    @RequiresPermissions("image:delete")
    @DeleteMapping("/d/{id}")
    public Response delete(@PathVariable String id) {
        Image image = imageService.getById(id);
        imageService.removeById(id);
        //删除数据库图片 并删除云存储的图片
        if(UploadConst.QINIU.equals(image.getSign())){
            try {
                qiniuService.delete(image.getPath());
            } catch (QiniuException e) {
                e.printStackTrace();
            }
        }else if(UploadConst.UPYUN.equals(image.getSign())){
            upYunService.delete(image.getPath());
        }
        return Response.ok();
    }

}
