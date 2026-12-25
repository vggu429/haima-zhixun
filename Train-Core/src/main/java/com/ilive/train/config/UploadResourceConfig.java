package com.ilive.train.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

/**
 * 本地上传文件静态资源映射
 *
 * <p>联调环境未接 OSS 时，文件落盘到 train.file.upload-dir，这里把 /uploads/** 映射到该目录，
 * 使 FileController 返回的相对 URL 可直接访问；接入 OSS 后本配置可移除。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Configuration
public class UploadResourceConfig implements WebMvcConfigurer {

    @Value("${train.file.upload-dir:./uploads}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        File dir = new File(uploadDir).getAbsoluteFile();
        String location = dir.getAbsolutePath().replace(File.separator, "/");
        if (!location.endsWith("/")) {
            location = location + "/";
        }
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + location);
    }
}
