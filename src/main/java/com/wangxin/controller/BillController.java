package com.wangxin.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.wangxin.componentHandler.BatchDeleteHandler;
import com.wangxin.domain.Bill;
import com.wangxin.domain.Provider;
import com.wangxin.domain.User;
import com.wangxin.service.serviceImpl.BillServiceImpl;
import com.wangxin.service.serviceImpl.ProviderServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.*;

@Slf4j
@Controller
public class BillController {
    @Autowired
    private BillServiceImpl billService;
    @Autowired
    private ProviderServiceImpl providerService;
    @Autowired
    private BatchDeleteHandler  batchDeleteHandler;
    @RequestMapping("/billlist")
    public String getbilllist(Model model, HttpSession session,
            @RequestParam(value = "productName",required=false) String productName,
             @RequestParam(value = "proContact",required=false) String proContact,
              @RequestParam(defaultValue = "1" ,value = "pageNum")Integer pageNum ){
        if(session.getAttribute("user") == null){
            return  "redirect:/syserror";
        }
        List<Bill> billList;
        PageHelper.startPage(pageNum,5);
        if((productName != null && !productName.equals(""))||(proContact != null && !proContact.equals(""))){
            billList=billService.queryBillByUserCode(productName,proContact);
        }else {
            billList=billService.queryBillByUserCode(null,null);
        }
        PageInfo<Bill> pageInfo = new PageInfo<>(billList);
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("productName", productName);
        model.addAttribute("proContact", proContact);
        return "billlist";
    }
    @RequestMapping("/billview")
    public String getbillview(@RequestParam Integer id,Model model,HttpSession session){
        if(session.getAttribute("user") == null){
            return  "redirect:/syserror";
        }
        Bill bill=billService.getBillview(id);
        model.addAttribute("bill",bill);
        return "billview";
    }
    @RequestMapping("/billmodify")
    public String billmodify(Integer id,Model model,HttpSession session){
        if(session.getAttribute("user") == null){
            return  "redirect:/syserror";
        }
        Bill bill=billService.getBillview(id);
        model.addAttribute("bill",bill);
        return "billmodify";
    }
    @PostMapping(value = "/billmodifysave")
    public String billmodifysave(@RequestParam Integer id,Bill bill,HttpSession session){
        if(session.getAttribute("user") == null){
            return  "redirect:/syserror";
        }
        bill.setModifyBy(((User)session.getAttribute("user")).getId());
        bill.setModifyDate(new Date());
        bill.setId(id);
        if(billService.billmodify(bill)==1){
            return "redirect:/billlist";
        }
        return "billmodify";
    }
    @PostMapping(value = "/billdelete")
    @ResponseBody
    public Map<String, String> billdelete(@RequestParam Integer id, HttpSession session){
        Map<String, String> result = new HashMap<>();
        if(session.getAttribute("user") == null){
            result.put("delResult", "false");
            return result;
        }
        try {
            log.info("开始删除顶订单{}",id);
            billService.billdelete(id);
            result.put("delResult", "true");
        } catch (Exception e) {
            log.info("s删除失败");
            result.put("delResult", "false");
        }
        return result;
    }

    @RequestMapping("/billadd")
    public String billadd(HttpSession session,Model model){
        if(session.getAttribute("user") == null){
            return  "redirect:/syserror";
        }
        Bill bill=new Bill();
        model.addAttribute("bill",bill);
        List<Provider> providers=providerService.getProvidersByUserCode(null);
        model.addAttribute("providers",providers);
        return "billadd";
    }
    @PostMapping(value = "/billaddsave")
    public String billaddsave(Bill bill,HttpSession session){
        if(session.getAttribute("user") == null){
            return  "redirect:/syserror";
        }
        bill.setCreatedBy(((User)session.getAttribute("user")).getId());
        bill.setCreationDate(new Date());
        if(billService.billadd(bill)==1){
            return "redirect:/billlist";
        }
        return "billadd";
    }
    @PostMapping("/billbatchDelete")
    @ResponseBody
    public Map<String, Object> batchDelete(@RequestParam("ids") String ids, HttpSession session) {
        return batchDeleteHandler.executeBatchDelete(
                ids,
                session,
                billService::batchDelete,
                "订单");
    }
}

