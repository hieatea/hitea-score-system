package com.score.scorebackend.mapper;
import com.score.scorebackend.entity.SysUser;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface SysUserMapper {
    //登录查询
    SysUser selectByUsernameAndPwd(@Param("username") String username, @Param("password") String password);
    List<SysUser> selectAll();
    List<SysUser> selectByRole(@Param("role") Integer role);
    List<SysUser> selectByClazzId(@Param("clazzId") Integer clazzId);
    int insert(SysUser user);
    int update(SysUser user);
    int deleteById(@Param("id") Integer id);
    SysUser selectById(@Param("id") Integer id);
}