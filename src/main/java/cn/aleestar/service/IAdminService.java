package cn.aleestar.service;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Admin;

public interface IAdminService {

    Admin findAdminByUsername(String username);

    Admin findOne();

    Response update(Admin admin);
}
