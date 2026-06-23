package com.score.scorebackend.mapper;
import com.score.scorebackend.entity.Major;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface MajorMapper {
    List<Major> selectAll();
    int insert(Major major);
    int update(Major major);
    int deleteById(@Param("id") Integer id);
    Major selectById(@Param("id") Integer id);
}