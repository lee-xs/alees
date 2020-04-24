package cn.aleestar.enums;

import cn.aleestar.dto.ResponseStatus;

public enum ResponseEnum {


    OK(ResponseStatus.OK,"操作成功！"),
    LOGIN(ResponseStatus.OK, "登录成功！"),
    ERR(ResponseStatus.ERR,"操作失败！"),
    INPUT_ERROR(ResponseStatus.ERR,"输入信息有误"),
    USER_NOT_EXIST(ResponseStatus.ERR,"用户名不存在"),
    PASSWORD_ERROR(ResponseStatus.ERR,"密码错误"),
    SYSTEM_UNKNOWN_ERROR(ResponseStatus.ERR,"系统未知错误"),
    PARAMETER_ERROR(ResponseStatus.ERR,"入参错误"),
    PARAMETER_IS_NULL(ResponseStatus.ERR,"必填参数为空"),
    CONTENT_EXISTS(ResponseStatus.ERR,"内容已存在"),
    CONTENT_NOT_EXISTS(ResponseStatus.ERR,"内容不存在"),
    UPLOAD_OK(ResponseStatus.OK, "上传成功！"),
    UPLOAD_ERR(ResponseStatus.ERR, "上传失败！"),
    DELETE_OK(ResponseStatus.OK, "删除成功！"),
    DELETE_ERR(ResponseStatus.ERR, "删除失败！"),
    LIKE_OK(ResponseStatus.OK, "点赞成功！"),
    LIKE_ERR(ResponseStatus.ERR, "不能重复点赞"),
    CHECK_PENDING(ResponseStatus.OK, "申请成功，待审核！");


    private Integer code;
    private String message;

    ResponseEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode(){
        return code;
    }

    public String getMessage(){
        return message;
    }
}
