package com.wangxin.controller;

import com.alibaba.fastjson.JSONArray;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.wangxin.componentHandler.BatchDeleteHandler;
import com.wangxin.domain.Role;
import com.wangxin.domain.User;
import com.wangxin.service.serviceImpl.RoleServiceImpl;
import com.wangxin.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.*;

@Slf4j
@Controller
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    RoleServiceImpl roleService;
    @Autowired
    private BatchDeleteHandler  batchDeleteHandler;
    @GetMapping("/test")
    public String test(){
        return "test.html";
    }
    @GetMapping({"/login","/"})
    public String login(){
        return "login.html";
    }
    @GetMapping("/welcome")
    public String welcome(HttpSession session){
        if(session.getAttribute("user")==null){
            return "redirect:/syserror";
        }else
        return "welcome.html";
    }
    @PostMapping("/dologin")
    public String dologin(@RequestParam String userCode, @RequestParam
                          String userPassword, Model model, HttpSession session){
        System.out.println("账号密码是"+userCode+"-"+userPassword);
        User user = userService.getUserByUserCode(userCode);
        if (user!=null) {
            if(userPassword.equals(user.getUserPassword())){
                session.setAttribute("user",user);
                return "redirect:/welcome";
            }else{
                model.addAttribute("error","密码不正确");
                return "login.html";
            }
        } else {
            model.addAttribute("error","用户名不正确");
            return "login.html";
        }
    }
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.removeAttribute("user");
        return "redirect:/login";
    }
    @GetMapping("/syserror")
    public String sysError(){
        return "syserror.html";
    }
    @RequestMapping("/userlist")
    public String getUserList(Model model,HttpSession session,
                              @RequestParam(value = "queryname",required=false) String queryUserName,
                              @RequestParam(value = "queryUserRole",required=false) String queryUserRole,
                              @RequestParam(defaultValue = "1",value = "pageNum") Integer pageNum) {
        if(session.getAttribute("user") == null){ //如果用户没有登录就直接来到userlist就回到syserror
            return "redirect:/syserror";
        }
        List<User> userList;
        PageHelper.startPage(pageNum,5);
        int _queryUserRole=0;  //给用户角色赋值
        if(queryUserRole != null && !queryUserRole.equals("")){
            _queryUserRole = Integer.parseInt(queryUserRole);
        }
        userList = userService.getUserListByPage(queryUserName,_queryUserRole);
        PageInfo<User> pageInfo = new PageInfo<>(userList);

        model.addAttribute("pageInfo", pageInfo);
        List<Role> roleList;
        roleList = roleService.getRolesByUserCode();
        model.addAttribute("roleList", roleList);
        model.addAttribute("queryUserName", queryUserName);
        model.addAttribute("queryUserRole", queryUserRole);

        return "userlist.html";
    }

    @RequestMapping("/useradd")
    public String addUser(HttpSession session,Model model){
        if(session.getAttribute("user") == null){
            return "redirect:/syserror";
        }
        User user=new User();
        model.addAttribute("user",user);
        return "useradd.html";
    }
    @PostMapping(value = "/useraddsave")
    public String addUserSave(User user,HttpSession session){
        user.setCreatedBy((((User)session.getAttribute("user")).getId()));
        user.setCreationDate(new Date());
        if(userService.add(user)==true){
            return "redirect:/userlist";
        }
        return "useradd";
    }

    @RequestMapping("/ucexist")
    @ResponseBody
    public Object ucexist(@RequestParam String userCode){
        String data="{\"userCode\":\"noexist\"}";  //初始化字符串
        if(userCode==null|| userCode.isEmpty()){  //如果userCode是空值
            data="{\"userCode\":\"exist\"}";  //空值直接返回已存在
        }
        else{
            User user = userService.selectUserCodeExist(userCode);
            if(user!=null)
                data="{\"userCode\":\"exist\"}";
            else
                data="{\"userCode\":\"noexist\"}";
        }
        return JSONArray.toJSONString(data);//将data转为json对象,并将结果发回给当前页面
    }

    @GetMapping("/userdelete")
    @ResponseBody
    public Map<String, Object> deleteUser(@RequestParam Integer id, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        if (session.getAttribute("user") == null) {
            result.put("delResult", "notlogin");
            return result;
        }
        if (id==((User)session.getAttribute("user")).getId()){
            result.put("delResult", "false");
            result.put("message", "不能删除自己哦");
            return result;
        }
        try {
            boolean deleteResult = userService.delete(id);
            result.put("delResult", deleteResult ? "true" : "false");
            result.put("message", deleteResult ? "删除成功" : "删除失败，用户不存在");
        } catch (Exception e) {
            log.info("用户删除异常");
            result.put("delResult", "false");
            result.put("message", "删除过程中出现错误");
        }
        return result;
    }
    @RequestMapping("/usermodify")
    public String getUserById(@RequestParam Integer id,Model model){
        User user = userService.getUserById(id);
        model.addAttribute("user",user);
        return "usermodify.html";
    }

    @PostMapping(value="/usermodifysave")
    public String modifyUserSave(User user,HttpSession session){
        user.setModifyBy(((User)session.getAttribute("user")).getId());
        user.setModifyDate(new Date());
        if(userService.modify(user)){
            return "redirect:/userlist";
        }
        return "usermodify.html ";
    }

    @RequestMapping(value="/userview")
    public String view(@RequestParam Integer id,Model model){
        User user = userService.getUserById(id);
        model.addAttribute("user",user);
        return "userview.html";
    }
    @RequestMapping("/pwdmodify")
    public String pwdmodify(@RequestParam Integer id,Model model,HttpSession session){
        if (session.getAttribute("user") == null) {
            return "redirect:/syserror";
        }
        User user = userService.getUserById(id);
        model.addAttribute("user",user);
        return "pwdmodify";
    }
    @RequestMapping(value = "/pwdmodify", params = "method=pwdmodify")
    @ResponseBody
    public Map<String, String> ajaxCheckPassword(@RequestParam String oldpassword, HttpSession session) {
        Map<String, String> result = new HashMap<>();
        if (session.getAttribute("user") == null) {
            result.put("result", "sessionerror");
            return result;
        }
        if (oldpassword == null || oldpassword.trim().isEmpty()) {
            result.put("result", "error");
            return result;
        }
        try {
            boolean isCorrect=userService.checkPassword(((User) session.getAttribute("user")).getId(),oldpassword);
            result.put("result", isCorrect ? "true" : "false");
        } catch (Exception e) {
            result.put("result", "false");
        }
        return result;
    }
    @PostMapping(value = "/pwdmodifysave")
    public String pwdmodifySave(@RequestParam("id") Integer id,
                                @RequestParam("userPassword") String userPassword,
                                HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/syserror";
        }
        User user = new User();
        user.setId(id);
        user.setUserPassword(userPassword);
        user.setModifyBy(((User) session.getAttribute("user")).getId());
        user.setModifyDate(new Date());
        if (userService.modify(user)) {
            return "redirect:/userlist";
        }
        return "pwdmodify";
    }
    @PostMapping("/batchDelete")
    @ResponseBody
    public Map<String, Object> batchDelete(@RequestParam("ids") String ids, HttpSession session) {
        return batchDeleteHandler.executeBatchDelete(
                ids,
                session,
                userService::batchDelete,
                "用户");
    }
}
