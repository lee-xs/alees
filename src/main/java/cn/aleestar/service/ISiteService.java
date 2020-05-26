package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Site;
import com.alibaba.fastjson.JSONObject;

public interface ISiteService {

    JSONObject siteInfo();

    Response updateInfo(Site site);

}
