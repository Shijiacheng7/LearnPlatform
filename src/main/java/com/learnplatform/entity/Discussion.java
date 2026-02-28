package com.learnplatform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 课程讨论区实体（评论/回复）
 */
@Data
@TableName("discussion")
public class Discussion {
    @TableId(type = IdType.AUTO)
    private Long id;                // 评论ID
    private Long courseId;          // 课程ID
    private Long userId;            // 评论用户ID
    private String content;         // 评论内容
    private Long parentId;          // 父评论ID（0为根评论）
    private LocalDateTime createTime;  // 创建时间
}
