package com.learnplatform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 教学资源实体（课件/视频/音频）
 */
@Data
@TableName("resource")
public class Resource {
    @TableId(type = IdType.AUTO)
    private Long id;                // 资源ID
    private String resourceName;    // 资源名称
    private Long courseId;          // 所属课程ID
    private Integer resourceType;   // 1-文档，2-视频，3-音频
    private String ossUrl;          // 阿里云OSS地址
    private Long uploadUserId;      // 上传用户ID
    private Integer viewCount;      // 访问量
    private LocalDateTime uploadTime;  // 上传时间
}
