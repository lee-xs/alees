package cn.aleestar.service.impl;

import cn.aleestar.entity.Role;
import cn.aleestar.mapper.RoleMapper;
import cn.aleestar.service.IRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService extends ServiceImpl<RoleMapper, Role> implements IRoleService {

}
