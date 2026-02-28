package com.learnplatform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 系统用户实体（对应sys_user表）
 */
@Data  // Lombok自动生成get/set/toString等
@TableName("sys_user")  // 关联数据库表名
public class SysUser {
    @TableId(type = IdType.AUTO)  // 主键自增
    private Long id;
    private String username;
    private String password;
    private String realName;  // 对应数据库real_name（下划线转驼峰）
    private Integer role;     // 1-管理员，2-教师，3-学生
    private String phone;
    private String email;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
