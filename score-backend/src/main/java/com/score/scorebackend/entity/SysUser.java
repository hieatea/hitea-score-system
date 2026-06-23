package com.score.scorebackend.entity;
import lombok.Data;

@Data
public class SysUser {
    private Integer id;
    private String username;
    private String password;
    private String realName;
    private Integer role; //0管理员 1教师 2学生
    private Integer clazzId;
}