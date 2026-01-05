package com.wangxin.service;

import com.wangxin.domain.User;

import java.util.List;

public interface UserService {
    User getUserByUserCode(String userCode);
    List<User> getUserListByPage(String userName,Integer userRole);

    boolean add(User user);
    User selectUserCodeExist(String userCode);
    boolean delete(Integer id);
    User getUserById(int id);
    boolean modify(User user);
    boolean checkPassword(Integer userId, String password);
    int batchDelete(List<Integer> ids);
}
