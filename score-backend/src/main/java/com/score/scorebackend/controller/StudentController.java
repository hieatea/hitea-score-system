package com.score.scorebackend.controller;

import com.score.scorebackend.mapper.ScoreMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private ScoreMapper scoreMapper;

    // 查询自己所有成绩
    @GetMapping("/score/{stuId}")
    public Map<String,Object> getMyScore(@PathVariable Integer stuId){
        Map<String,Object> map = new HashMap<>();
        map.put("code",200);
        map.put("data",scoreMapper.selectByStudentId(stuId));
        return map;
    }
}