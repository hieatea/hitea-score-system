package com.score.scorebackend.entity;
import lombok.Data;

@Data
public class Score {
    private Integer id;
    private Integer studentId;
    private Integer courseId;
    private Integer teacherId;
    private Double score;
}