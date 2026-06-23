package com.score.scorebackend.mapper;
import com.score.scorebackend.entity.Score;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ScoreMapper {
    List<Score> selectByStudentId(@Param("stuId") Integer stuId);
    List<Score> selectByTeacherId(@Param("teaId") Integer teaId);
    int insert(Score score);
    int updateScore(@Param("stuId") Integer stuId,@Param("courseId") Integer courseId,@Param("score") Double score);
    int deleteByStuAndCourse(@Param("stuId") Integer stuId,@Param("courseId") Integer courseId);
}