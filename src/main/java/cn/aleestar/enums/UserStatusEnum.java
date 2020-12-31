package cn.aleestar.enums;

/**
 * @Description 用户当前状态
 * @Author liixn
 * @Date 2020/12/28
 */
public enum  UserStatusEnum {

    notActivate("0", "未激活"),
    normal("1", "正常"),
    freeze("2", "冻结");

    public String status;
    public String data;

    UserStatusEnum(String status, String data) {
        this.status = status;
        this.data = data;
    }
}
