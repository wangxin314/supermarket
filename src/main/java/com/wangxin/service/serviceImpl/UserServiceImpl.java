package com.wangxin.service.serviceImpl;

import com.wangxin.dao.UserMapper;
import com.wangxin.domain.User;
import com.wangxin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;
    public User getUserByUserCode(String userCode) {
        return userMapper.getUserByUserCode(userCode);
    }
    @Override
    public List<User> getUserListByPage(String queryUserName, Integer queryUserRole) {
        return userMapper.getUserListByPage(queryUserName,queryUserRole);
    }
    @Override
    public boolean add(User user) {
        return userMapper.add(user)>0;
    }
    @Override
    public User selectUserCodeExist(String userCode) {
        return userMapper.getUserByUserCode(userCode);
    }
    @Override
    public boolean delete(Integer id) {
        return userMapper.delete(id)==1;
    }
    @Override
    public User getUserById(int id) {
       return userMapper.getUserById(id);
    }
    @Override
    public boolean modify(User user) {
       return userMapper.modify(user)==1;
    }
    @Override
    public boolean checkPassword(Integer userId, String password) {
        User user = userMapper.getUserById(userId);
        if (user != null && user.getUserPassword() != null) {
            return user.getUserPassword().equals(password);
        }
        return false;
    }
    @Override
    @Transactional
    public int batchDelete(List<Integer> ids) {
        return userMapper.batchDelete(ids);
    }

}
