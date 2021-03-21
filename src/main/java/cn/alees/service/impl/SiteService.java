package cn.alees.service.impl;


import cn.alees.entity.Site;
import cn.alees.mapper.SiteMapper;
import cn.alees.service.ISiteService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class SiteService extends ServiceImpl<SiteMapper, Site> implements ISiteService {

}
