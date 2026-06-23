package com.score.scorebackend.controller;

import com.score.scorebackend.entity.SysUser;
import com.score.scorebackend.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    private SysUserMapper userMapper;

    @PostMapping
    public Map<String,Object> login(@RequestBody SysUser loginUser){
        Map<String,Object> res = new HashMap<>();
        SysUser user = userMapper.selectByUsernameAndPwd(loginUser.getUsername(), loginUser.getPassword());
        if(user != null){
            res.put("code",200);
            res.put("msg","登录成功");
            res.put("data",user);
        }else{
            res.put("code",500);
            res.put("msg","账号或密码错误");
        }
        return res;
    }
}