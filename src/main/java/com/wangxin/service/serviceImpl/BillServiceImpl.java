package com.wangxin.service.serviceImpl;

import com.wangxin.dao.BillMapper;
import com.wangxin.domain.Bill;
import com.wangxin.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BillServiceImpl implements BillService {
    @Autowired
    private BillMapper billMapper;
    @Override
    public List<Bill> queryBillByUserCode(String productName, String proContact) {
        return billMapper.queryBillByUserCode(productName,proContact);
    }
    @Override
    public Bill getBillview(Integer id) {
        return billMapper.getBillview(id);
    }
    @Override
    public int billmodify(Bill bill) {
        return billMapper.billmodify(bill);
    }
    @Override
    public int billdelete(Integer id) {
        return billMapper.billdelete(id);
    }
    @Override
    public int billadd(Bill bill) {
        return  billMapper.billadd(bill);
    }
    @Override
    public int batchDelete(List<Integer> ids) {
        return billMapper.batchDelete(ids);
    }
}
