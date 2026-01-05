package com.wangxin.dao;

import com.wangxin.domain.Bill;


import java.util.List;

public interface BillMapper {
    List<Bill> queryBillByUserCode(String productName,String proContact);
    Bill getBillview(Integer id);
    int billmodify(Bill bill);
    int billdelete(Integer id);
    int billadd(Bill bill);
    int batchDelete(List<Integer> ids);

}
