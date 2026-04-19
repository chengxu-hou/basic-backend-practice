package com.sky.config;

import com.sky.utils.LocalFileUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 配置类，创建本地文件上传工具类对象
 */
@Configuration
@Slf4j
public class LocalFileConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public LocalFileUtil localFileUtil() {
        log.info("开始创建本地文件上传工具类对象...");
        return new LocalFileUtil();
    }
}
