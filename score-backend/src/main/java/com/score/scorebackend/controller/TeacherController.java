package com.score.scorebackend.controller;

import com.score.scorebackend.entity.Score;
import com.score.scorebackend.entity.SysUser;
import com.score.scorebackend.mapper.ScoreMapper;
import com.score.scorebackend.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
    @Autowired
    private ScoreMapper scoreMapper;
    @Autowired
    private SysUserMapper userMapper;

    // 根据班级查学生
    @GetMapping("/student/{clazzId}")
    public Map<String,Object> getStuByClazz(@PathVariable Integer clazzId){
        Map<String,Object> map = new HashMap<>();
        List<SysUser> list = userMapper.selectByClazzId(clazzId);
        map.put("code",200);
        map.put("data",list);
        return map;
    }

    // 录入成绩
    @PostMapping("/score/add")
    public Map<String,Object> addScore(@RequestBody Score score){
        Map<String,Object> map = new HashMap<>();
        scoreMapper.insert(score);
        map.put("code",200);
        map.put("msg","成绩录入成功");
        return map;
    }

    // 修改成绩
    @PutMapping("/score/update")
    public Map<String,Object> updateScore(@RequestParam Integer stuId,@RequestParam Integer courseId,@RequestParam Double score){
        Map<String,Object> map = new HashMap<>();
        scoreMapper.updateScore(stuId,courseId,score);
        map.put("code",200);
        map.put("msg","成绩修改成功");
        return map;
    }

    // 删除学生单科成绩
    @DeleteMapping("/score/del")
    public Map<String,Object> delScore(@RequestParam Integer stuId,@RequestParam Integer courseId){
        Map<String,Object> map = new HashMap<>();
        scoreMapper.deleteByStuAndCourse(stuId,courseId);
        map.put("code",200);
        map.put("msg","成绩删除成功");
        return map;
    }

    // 查询自己授课相关成绩
    @GetMapping("/score/{teaId}")
    public Map<String,Object> getTeaScore(@PathVariable Integer teaId){
        Map<String,Object> map = new HashMap<>();
        map.put("code",200);
        map.put("data",scoreMapper.selectByTeacherId(teaId));
        return map;
    }
}