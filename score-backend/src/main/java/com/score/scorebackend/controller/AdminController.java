package com.score.scorebackend.controller;

import com.score.scorebackend.entity.Clazz;
import com.score.scorebackend.entity.Course;
import com.score.scorebackend.entity.Major;
import com.score.scorebackend.entity.SysUser;
import com.score.scorebackend.mapper.ClazzMapper;
import com.score.scorebackend.mapper.CourseMapper;
import com.score.scorebackend.mapper.MajorMapper;
import com.score.scorebackend.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private MajorMapper majorMapper;
    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private CourseMapper courseMapper;
    @Autowired
    private SysUserMapper userMapper;

    // 专业CRUD
    @GetMapping("/major/list")
    public Map<String,Object> getMajorList(){
        Map<String,Object> map = new HashMap<>();
        map.put("code",200);
        map.put("data",majorMapper.selectAll());
        return map;
    }
    @PostMapping("/major/add")
    public Map<String,Object> addMajor(@RequestBody Major major){
        Map<String,Object> map = new HashMap<>();
        majorMapper.insert(major);
        map.put("code",200);
        map.put("msg","新增成功");
        return map;
    }
    @PutMapping("/major/update")
    public Map<String,Object> updateMajor(@RequestBody Major major){
        Map<String,Object> map = new HashMap<>();
        majorMapper.update(major);
        map.put("code",200);
        map.put("msg","修改成功");
        return map;
    }
    @DeleteMapping("/major/del/{id}")
    public Map<String,Object> delMajor(@PathVariable Integer id){
        Map<String,Object> map = new HashMap<>();
        majorMapper.deleteById(id);
        map.put("code",200);
        map.put("msg","删除成功");
        return map;
    }

    // 班级CRUD
    @GetMapping("/clazz/list")
    public Map<String,Object> getClazzList(){
        Map<String,Object> map = new HashMap<>();
        map.put("code",200);
        map.put("data",clazzMapper.selectAll());
        return map;
    }
    @PostMapping("/clazz/add")
    public Map<String,Object> addClazz(@RequestBody Clazz clazz){
        Map<String,Object> map = new HashMap<>();
        clazzMapper.insert(clazz);
        map.put("code",200);
        map.put("msg","新增成功");
        return map;
    }
    @PutMapping("/clazz/update")
    public Map<String,Object> updateClazz(@RequestBody Clazz clazz){
        Map<String,Object> map = new HashMap<>();
        clazzMapper.update(clazz);
        map.put("code",200);
        map.put("msg","修改成功");
        return map;
    }
    @DeleteMapping("/clazz/del/{id}")
    public Map<String,Object> delClazz(@PathVariable Integer id){
        Map<String,Object> map = new HashMap<>();
        clazzMapper.deleteById(id);
        map.put("code",200);
        map.put("msg","删除成功");
        return map;
    }

    // 课程CRUD
    @GetMapping("/course/list")
    public Map<String,Object> getCourseList(){
        Map<String,Object> map = new HashMap<>();
        map.put("code",200);
        map.put("data",courseMapper.selectAll());
        return map;
    }
    @PostMapping("/course/add")
    public Map<String,Object> addCourse(@RequestBody Course course){
        Map<String,Object> map = new HashMap<>();
        courseMapper.insert(course);
        map.put("code",200);
        map.put("msg","新增成功");
        return map;
    }
    @PutMapping("/course/update")
    public Map<String,Object> updateCourse(@RequestBody Course course){
        Map<String,Object> map = new HashMap<>();
        courseMapper.update(course);
        map.put("code",200);
        map.put("msg","修改成功");
        return map;
    }
    @DeleteMapping("/course/del/{id}")
    public Map<String,Object> delCourse(@PathVariable Integer id){
        Map<String,Object> map = new HashMap<>();
        courseMapper.deleteById(id);
        map.put("code",200);
        map.put("msg","删除成功");
        return map;
    }

    // 用户管理
    @GetMapping("/user/list")
    public Map<String,Object> getUserList(){
        Map<String,Object> map = new HashMap<>();
        map.put("code",200);
        map.put("data",userMapper.selectAll());
        return map;
    }
    @PostMapping("/user/add")
    public Map<String,Object> addUser(@RequestBody SysUser user){
        Map<String,Object> map = new HashMap<>();
        userMapper.insert(user);
        map.put("code",200);
        map.put("msg","新增账号成功");
        return map;
    }
    @PutMapping("/user/update")
    public Map<String,Object> updateUser(@RequestBody SysUser user){
        Map<String,Object> map = new HashMap<>();
        userMapper.update(user);
        map.put("code",200);
        map.put("msg","修改账号成功");
        return map;
    }
    @DeleteMapping("/user/del/{id}")
    public Map<String,Object> delUser(@PathVariable Integer id){
        Map<String,Object> map = new HashMap<>();
        userMapper.deleteById(id);
        map.put("code",200);
        map.put("msg","删除账号成功");
        return map;
    }
}