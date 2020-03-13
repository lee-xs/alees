package cn.aleestar.service;

import cn.aleestar.entity.Notice;

import java.util.List;

public interface INoticeService {

    List<Notice> findByState();

}
