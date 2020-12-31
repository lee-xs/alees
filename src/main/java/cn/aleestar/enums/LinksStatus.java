package cn.aleestar.enums;

/**
 * 友情链接状态
 */
public enum LinksStatus {

    AUDIT("0"), //待审核
    NORMAL("1"), //正常显示
    CANCEL("2"); //取消 删除

    public String status;

    LinksStatus(String status){
        this.status = status;
    }

}
