package com.score.scorebackend.mapper;
import com.score.scorebackend.entity.Course;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CourseMapper {
    List<Course> selectAll();
    int insert(Course course);
    int update(Course course);
    int deleteById(@Param("id") Integer id);
    Course selectById(@Param("id") Integer id);
}