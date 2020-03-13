package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Site;

public interface ISiteService {

    Site siteInfo();

    Response updateInfo(Site site);

}
