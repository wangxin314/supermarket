package com.wangxin.dao;

import com.wangxin.domain.User;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface UserMapper {
    User getUserByUserCode(String usreCode);
    List<User>  getUserListByPage(String userName,Integer userRole);

    int add(User user);
    int delete(Integer id);

    User getUserById(int id);
    int modify(User user);
    int batchDelete(List<Integer> ids);
}
