package com.example.grademanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("score")
public class Score {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long studentId;
    private Long courseId;
    private Long teacherCourseId;
    private BigDecimal score;
    private BigDecimal usualScore;
    private BigDecimal totalScore;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}