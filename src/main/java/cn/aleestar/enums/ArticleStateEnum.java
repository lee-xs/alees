package cn.aleestar.enums;

public enum ArticleStateEnum {

    /**
     * 回收站
     */
    RECYCLE(0),

    /**
     * 已发布
     */
    PUBLISHED(1),

    /**
     * 草稿
     */
    DRAFT(2);

    private Integer state;

    ArticleStateEnum(Integer state){
        this.state = state;
    }

    public Integer getState(){
        return state;
    }

}
