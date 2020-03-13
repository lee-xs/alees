package cn.aleestar.enums;

/**
 * 友情链接状态
 */
public enum LinksStateEnum {

    /**
     * 待审核
     */
    AUDIT(0),

    /**
     * 正常显示
     */
    NORMAL(1),

    /**
     * 取消 删除
     */
    CANCEL(2);

    private Integer state;

    LinksStateEnum(Integer state){
        this.state = state;
    }

    public Integer getState(){
        return state;
    }
}
