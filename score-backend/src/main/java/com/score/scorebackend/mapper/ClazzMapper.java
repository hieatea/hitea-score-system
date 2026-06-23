package com.score.scorebackend.mapper;
import com.score.scorebackend.entity.Clazz;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ClazzMapper {
    List<Clazz> selectAll();
    List<Clazz> selectByMajorId(@Param("majorId") Integer majorId);
    int insert(Clazz clazz);
    int update(Clazz clazz);
    int deleteById(@Param("id") Integer id);
}