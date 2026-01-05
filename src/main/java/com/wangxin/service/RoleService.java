package com.wangxin.service;

import com.wangxin.domain.Role;

import java.util.List;

public interface RoleService {
    List<Role> getRolesByUserCode();
}
