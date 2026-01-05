package com.wangxin;

import com.wangxin.domain.User;
import com.wangxin.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class MyApplicationTests {
    @Autowired
    UserService userService;
    @Test
    public void testGetUserListByPage() {
        int count = 0;
        String userName = null;
        int userRole = 0;
        List<User> userList=userService.getUserListByPage(userName,userRole);
        for (User user : userList) {
            System.out.println("ID:" + user.getId() +
                    " 用户帐号：" + user.getUserCode() +
                    " 用户姓名:" + user.getUserName() +
                    " 用户角色:" + user.getRole().getRoleName() +
                    " 地址:" + user.getAddress());
        }
    }
}
