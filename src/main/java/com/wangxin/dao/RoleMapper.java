package com.wangxin.dao;

import com.wangxin.domain.Role;

import java.util.List;

public interface RoleMapper {
    List<Role> getRolesByUserCode();
}
