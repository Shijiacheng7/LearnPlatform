package com.learnplatform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 学习记录实体（学生-课程关联）
 */
@Data
@TableName("learn_record")
public class LearnRecord {
    @TableId(type = IdType.AUTO)
    private Long id;                // 记录ID
    private Long studentId;         // 学生ID
    private Long courseId;          // 课程ID
    private BigDecimal learnProgress;  // 学习进度（%）
    private Integer score;          // 课程成绩
    private Integer learnTime;      // 学习时长（分钟）
    private LocalDateTime updateTime;  // 更新时间
}
