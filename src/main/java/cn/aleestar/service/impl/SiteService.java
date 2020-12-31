package cn.aleestar.service.impl;


import cn.aleestar.entity.Site;
import cn.aleestar.mapper.SiteMapper;
import cn.aleestar.service.ISiteService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class SiteService extends ServiceImpl<SiteMapper, Site> implements ISiteService {

}
