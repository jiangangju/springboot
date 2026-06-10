package com.zsp.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zsp.model.entity.Admin;
import com.zsp.service.AdminService;
import com.zsp.util.JwtUtil;
import com.zsp.util.MyResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@Slf4j
@CrossOrigin
public class AdminController {
    @Autowired
    AdminService adminService;

    // /admin/login  不带token
    @PostMapping("/login")
    public MyResponse<Admin> login(@RequestBody Admin admin){
        log.info("===========AdminController=======login(@RequestBody Admin admin)==========");
        MyResponse<Admin> result = new MyResponse<Admin>();
        //System.out.println(admin);
        QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_login_name",admin.getUserLoginName());
        queryWrapper.eq("user_pass",admin.getUserPass());
        Admin one = adminService.getOne(queryWrapper);
        if(one==null || one.getUserId()==null){
            //用户名密码错误
            result.setMsg("登录失败");
            result.setSuccess(false);
        }else{
            //找到了
            result.setMsg("登录成功");
            result.setObj(one);
            result.setSuccess(true);
        }
        return result;
    }

    //带token
    @PostMapping("/login2")
    public MyResponse<Map<String,Object>> login2(@RequestBody Admin admin){
        log.info("===========AdminController=======login(@RequestBody Admin admin)==========");
        MyResponse<Map<String,Object>> result = new MyResponse<Map<String,Object>>();
        //System.out.println(admin);
        QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_login_name",admin.getUserLoginName());
        queryWrapper.eq("user_pass",admin.getUserPass());
        Admin one = adminService.getOne(queryWrapper);
        if(one==null || one.getUserId()==null){
            //用户名密码错误
            result.setMsg("登录失败");
            result.setSuccess(false);
        }else{
            //找到了
            result.setMsg("登录成功");
            // 创建Map，创建token
            Map<String,Object> map = new HashMap<>();
            //创建token
            String token = JwtUtil.createToken(one.getUserLoginName(),null,JwtUtil.REMEMBER_EXPIRATION_TIME);
            map.put("token",token);
            //存放对象
            map.put("admin",one);
            result.setObj(map);
            result.setSuccess(true);
        }
        return result;
    }
}
