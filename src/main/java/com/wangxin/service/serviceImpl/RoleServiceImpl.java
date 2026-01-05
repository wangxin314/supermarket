package com.wangxin.service.serviceImpl;

import com.wangxin.dao.RoleMapper;
import com.wangxin.domain.Role;
import com.wangxin.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    RoleMapper roleMapper;
    @Override
    public List<Role> getRolesByUserCode() {
        return roleMapper.getRolesByUserCode();
    }
}
