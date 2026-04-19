package com.sky.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/**
 * 本地文件上传工具类
 */
@Component
@Slf4j
public class LocalFileUtil {

    @Value("${sky.local.path}")
    private String basePath;

    public String upload(MultipartFile file) {
        // 1. 获取原文件名并提取后缀 (.png, .jpg 等)
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));

        // 2. 使用 UUID 生成唯一文件名，防止覆盖
        String fileName = UUID.randomUUID().toString() + extension;

        try {
            // 3. 检查目录是否存在
            File dir = new File(basePath);
            if (!dir.exists()) dir.mkdirs();

            // 4. 将文件保存到硬盘
            file.transferTo(new File(basePath + fileName));

            log.info("文件上传成功，保存于：{}", basePath + fileName);
            return fileName;
        } catch (IOException e) {
            log.error("文件上传失败：{}", e.getMessage());
            throw new RuntimeException("文件上传失败");
        }
    }
}
