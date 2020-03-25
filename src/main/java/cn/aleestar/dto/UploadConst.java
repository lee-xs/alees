package cn.aleestar.dto;

public class UploadConst {

    /**
     * 七牛云存储标识
     */
    public static final String QINIU = "qiniu";

    /**
     * 又拍云存储标识
     */
    public static final String UPYUN = "upyun";

    /**
     * 默认上传到七牛
     */
    public static String uploadMode = UploadConst.QINIU;

}
