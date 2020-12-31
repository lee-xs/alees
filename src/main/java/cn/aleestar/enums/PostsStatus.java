package cn.aleestar.enums;

public enum PostsStatus {

    DRAFT("0"), //回收站
    PUBLISHED("1"), //已发布
    RECYCLE("2"); //草稿

    public String status;

    PostsStatus(String status){
        this.status = status;
    }

}
