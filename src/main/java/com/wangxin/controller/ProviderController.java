package com.wangxin.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.wangxin.componentHandler.BatchDeleteHandler;
import com.wangxin.domain.Provider;
import com.wangxin.domain.User;
import com.wangxin.service.serviceImpl.ProviderServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.*;

@Controller
public class ProviderController {

    @Autowired
    private ProviderServiceImpl providerService;
    @Autowired
    private BatchDeleteHandler  batchDeleteHandler;
    @RequestMapping("/providerlist")
    public String getProviderList(
            Model model,
            HttpSession session,
            @RequestParam(value = "proContact", required = false) String proContact,
            @RequestParam(defaultValue = "1", value = "pageNum") Integer pageNum) {
        if (session.getAttribute("user") == null) {
            return "redirect:/syserror";
        }
        int pageSize = 5;
        PageHelper.startPage(pageNum, pageSize);
        List<Provider> providerList;
        if (proContact != null && !proContact.trim().isEmpty()) {
            providerList = providerService.getProvidersByUserCode(proContact.trim());
        } else {
            providerList = providerService.getProvidersByUserCode(null) ;
        }
        PageInfo<Provider> pageInfo = new PageInfo<>(providerList);
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("proContact", proContact);
        return "providerlist";
    }
    @RequestMapping("/providerview")
    public String getProviderView(@RequestParam Integer id,Model model,HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/syserror";
        }
        Provider provider= providerService.getProviderId(id);
        model.addAttribute("provider",provider);
        return "providerview.html";
    }
    @RequestMapping("/providermodify")
    public String modifyProvider(@RequestParam Integer id,Model model,HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/syserror";
        }
        Provider provider= providerService.getProviderId(id);
        model.addAttribute("provider",provider);
        return "providermodify.html";
    }
    @PostMapping(value="/providermodifysave")
    public String modifyUserSave(Provider provider, HttpSession session){
        provider.setModifyBy(((User)session.getAttribute("user")).getId());
        provider.setModifyDate(new Date());
        if(providerService.modify(provider)==1){
            return "redirect:/providerlist";
        }
        return "providermodify.html ";
    }
    @RequestMapping("/providerdelete")
    public @ResponseBody Map<String,Object> deleteProvider(@RequestParam Integer id, HttpSession session){
        Map<String,Object> map = new HashMap<>();
        if (session.getAttribute("user") == null) {
            map.put("delResult","notLogin");
            return map;
        }
        int x=providerService.delete(id);
        if(x==1){
            map.put("delResult","true");
        }else{
            map.put("delResult","false");
        }
        return map;
    }
    @RequestMapping("/provideradd")
    public String addProvider(HttpSession session,Model model){
        if (session.getAttribute("user") == null) {
            return "redirect:/syserror";
        }
        Provider provider=new Provider();
        model.addAttribute("provider",provider);
        return "provideradd.html";
    }
    @PostMapping(value = "provideraddsave")
    public String addproviderSave(Provider provider, HttpSession session){
        provider.setCreatedBy(((User)session.getAttribute("user")).getId());
        provider.setCreationDate(new Date());
        provider.setModifyDate(new Date());
        if(providerService.provideradd(provider)==1){
            return "redirect:/providerlist";
        }
        return "provideradd.html ";
    }

    @PostMapping("/providerbatchDelete")
    @ResponseBody
    public Map<String, Object> batchDelete(@RequestParam("ids") String ids, HttpSession session) {
        return batchDeleteHandler.executeBatchDelete(
                ids,
                session,
                providerService::batchDelete,
                "供应商");
    }
}