package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Admin;
import cn.aleestar.entity.Site;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.SiteMapper;
import cn.aleestar.service.ISiteService;
import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class SiteService implements ISiteService {

    @Autowired
    private SiteMapper siteMapper;

    @Autowired
    private ArticleService articleService;

    @Autowired
    private AdminService adminService;

    /**
     * 获取站点信息
     * @return
     */
    @Override
    @Cacheable(value = CacheConst.SITE)
    public JSONObject siteInfo() {
        Site site = new Site();
        site = siteMapper.selectById(site.getId());
        site.setArticles(articleService.findCount());

        Admin admin = adminService.findOne();
        admin.setSalt(null);
        admin.setPassword(null);


        JSONObject o = new JSONObject();
        o.put("site", site);
        o.put("admin", admin);
        return o;
    }

    /**
     * 修改站点信息
     * @param site
     * @return
     */
    @Override
    @CacheEvict(value = CacheConst.SITE, allEntries = true, beforeInvocation = true)
    public Response updateInfo(Site site) {
        if(siteMapper.updateById(site) == 1){
            return Response.info(ResponseEnum.OK);
        }
        return Response.info(ResponseEnum.ERR);
    }


}
