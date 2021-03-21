package cn.alees.service.impl;

import cn.alees.entity.Role;
import cn.alees.mapper.RoleMapper;
import cn.alees.service.IRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class RoleService extends ServiceImpl<RoleMapper, Role> implements IRoleService {

}
