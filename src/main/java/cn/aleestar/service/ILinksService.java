package cn.aleestar.service;

import cn.aleestar.entity.Links;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

@Service
public interface ILinksService extends IService<Links>, ISortService<Links> {

}
