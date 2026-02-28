package com.learnplatform.util;

import com.aliyun.oss.ClientException;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.OSSException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/**
 * 阿里云OSS工具类（开源友好版：从配置文件读取敏感信息，无硬编码）
 */
@Component
@Slf4j
public class AliOssUtil {

    // 从配置文件读取（公共配置从application.yml，敏感配置从application-dev.yml）
    @Value("${aliyun.oss.endpoint}")
    private String endpoint;
    @Value("${aliyun.oss.access-key-id}")
    private String accessKeyId;
    @Value("${aliyun.oss.access-key-secret}")
    private String accessKeySecret;
    @Value("${aliyun.oss.bucket-name}")
    private String bucketName;

    /**
     * 字节数组上传（通用场景）
     */
    public String upload(byte[] bytes, String objectName) {
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        try {
            ossClient.putObject(bucketName, objectName, new ByteArrayInputStream(bytes));
        } catch (OSSException oe) {
            log.error("OSS上传异常：错误码={}, 信息={}", oe.getErrorCode(), oe.getErrorMessage());
            throw new RuntimeException("文件上传失败：" + oe.getErrorMessage());
        } catch (ClientException ce) {
            log.error("OSS客户端异常：{}", ce.getMessage());
            throw new RuntimeException("OSS连接失败：" + ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
        String fileUrl = "https://" + bucketName + "." + endpoint + "/" + objectName;
        log.info("文件上传成功：{}", fileUrl);
        return fileUrl;
    }

    /**
     * MultipartFile上传（Web场景，自动生成唯一文件名）
     */
    public String upload(MultipartFile file) throws IOException {
        // 生成唯一文件名（避免重复）
        String originalFilename = file.getOriginalFilename();
        assert originalFilename != null;
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String objectName = "resource/" + UUID.randomUUID() + suffix;

        // 调用上传方法
        return this.upload(file.getInputStream(), objectName);
    }

    /**
     * InputStream上传（底层方法）
     */
    public String upload(InputStream inputStream, String objectName) {
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        try {
            ossClient.putObject(bucketName, objectName, inputStream);
        } catch (OSSException oe) {
            log.error("OSS上传异常：错误码={}, 信息={}", oe.getErrorCode(), oe.getErrorMessage());
            throw new RuntimeException("文件上传失败：" + oe.getErrorMessage());
        } catch (ClientException ce) {
            log.error("OSS客户端异常：{}", ce.getMessage());
            throw new RuntimeException("OSS连接失败：" + ce.getMessage());
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
        String fileUrl = "https://" + bucketName + "." + endpoint + "/" + objectName;
        log.info("文件上传成功：{}", fileUrl);
        return fileUrl;
    }
}
