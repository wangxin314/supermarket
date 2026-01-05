package com.wangxin;

import com.wangxin.domain.Role;
import com.wangxin.service.serviceImpl.RoleServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
@SpringBootTest
public class RoleTests {
    @Autowired
    RoleServiceImpl roleService;
    @Test
    public void test(){
        List<Role> role=roleService.getRolesByUserCode();
        for(Role role1:role){
            System.out.println(role1);
        }
    }
}
