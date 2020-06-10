package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Admin;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.AdminMapper;
import cn.aleestar.service.IAdminService;
import cn.aleestar.utils.CheckUtils;
import cn.aleestar.utils.PasswordUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

@Service
public class AdminService implements IAdminService {

    @Autowired
    private AdminMapper adminMapper;

    /**
     * 根据用户名查询管理员的用户信息
     * @param username
     * @return
     */
    public Admin findAdminByUsername(String username){
        return adminMapper.findAdminByUsername(username);
    }

    @Override
    public Admin findOne(){
        return adminMapper.findOne();
    }

    /**
     * 修改博主信息
     * @param admin
     * @return
     */
    @Override
    @CacheEvict(value = CacheConst.SITE, allEntries = true, beforeInvocation = true)
    public Response update(Admin admin) {
        Admin oldAdmin = findOne();
        String salt = oldAdmin.getSalt();
        //判断是否修改密码
        if(CheckUtils.isNullStr(admin.getPassword())){
            admin.setPassword(oldAdmin.getPassword());
        }else{
            admin.setPassword(PasswordUtils.encryption(salt, admin.getPassword()));
        }

        if(adminMapper.updateById(admin) == 1){
            return Response.info(ResponseEnum.OK);
        }
        return Response.info(ResponseEnum.ERR);
    }

}
