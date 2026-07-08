package com.example.studentserver.Controller;

import com.example.studentserver.common.Result;
import com.example.studentserver.entity.SysUser;
import com.example.studentserver.mapper.SysUserMapper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    SysUserMapper sysUserMapper;

    @PostMapping("/login")
    public Result<?> login(@RequestBody SysUser user){
        SysUser loginUser = sysUserMapper.login(user.getUsername(),user.getPassword());
        if(loginUser != null){
            return Result.success("登录成功");
        }else{
            return Result.fail("账号密码错误");
        }
    }
}