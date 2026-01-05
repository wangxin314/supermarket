package com.wangxin;

import com.wangxin.domain.Bill;
import com.wangxin.service.serviceImpl.BillServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class BillTests {
    @Autowired
    BillServiceImpl billService;
    @Test
    public void test(){
        List<Bill> billList=billService.queryBillByUserCode(null,null);
        for(Bill bill:billList){
            System.out.println(bill);
        }
    }
}
