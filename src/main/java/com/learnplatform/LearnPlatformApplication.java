package com.learnplatform;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 学习平台后端启动类
 * Spring Boot 4.0.3 + JDK 21
 */
@SpringBootApplication
@MapperScan("com.learnplatform.mapper")  // 扫描Mapper接口包
public class LearnPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearnPlatformApplication.class, args);
        System.out.println("===== 学习平台后端启动成功（Spring Boot 4.0.3） =====");
    }

}
