package com.wangxin.service;

import com.wangxin.domain.Bill;

import java.util.List;

public interface BillService {
    List<Bill> queryBillByUserCode(String productName, String proContact);

    Bill getBillview(Integer id);

    int billmodify(Bill bill);

    int billdelete(Integer id);

    int billadd(Bill bill);

    int batchDelete(List<Integer> ids);
}
