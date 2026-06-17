package com.example.grademanagement.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("clazz")
public class Clazz {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String clazzName;
    private String clazzCode;
    private Long majorId;
    // 新增年级字段，和数据库grade对应
    private String grade;
    private LocalDateTime createTime;
}