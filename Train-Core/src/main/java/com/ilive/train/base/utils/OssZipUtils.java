package com.ilive.train.base.utils;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.OSSObject;
import com.aliyun.oss.model.OSSObjectSummary;
import com.aliyun.oss.model.ObjectListing;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 阿里云OSS ZIP压缩工具类
 * 提供将OSS中的多个文件按照指定目录结构压缩成ZIP文件的功能
 */
public class OssZipUtils {

    private static final Logger logger = LoggerFactory.getLogger(OssZipUtils.class);

    private OssZipUtils() {
        // 私有构造函数，防止实例化
    }

    /**
     * 将OSS中的多个文件按照指定目录结构压缩成ZIP文件并上传到OSS
     *
     * @param endpoint OSS访问域名
     * @param accessKeyId 访问密钥ID
     * @param accessKeySecret 访问密钥
     * @param bucketName Bucket名称
     * @param fileMappings 文件映射关系：key=OSS对象键, value=ZIP中的相对路径
     * @param zipFileName 生成的ZIP文件名（OSS中的对象键）
     * @throws IOException IO异常
     */
    public static void compressFilesToZip(String endpoint, String accessKeyId,
                                          String accessKeySecret, String bucketName,
                                          Map<String, String> fileMappings, String zipFileName) throws IOException {
        OSS ossClient = null;
        try {
            ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
            compressFilesToZip(ossClient, bucketName, fileMappings, zipFileName);
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }

    /**
     * 将OSS中的多个文件按照指定目录结构压缩成ZIP文件并上传到OSS（使用已存在的OSS客户端）
     *
     * @param ossClient OSS客户端实例
     * @param bucketName Bucket名称
     * @param fileMappings 文件映射关系：key=OSS对象键, value=ZIP中的相对路径
     * @param zipFileName 生成的ZIP文件名（OSS中的对象键）
     * @throws IOException IO异常
     */
    public static void compressFilesToZip(OSS ossClient, String bucketName,
                                          Map<String, String> fileMappings, String zipFileName) throws IOException {
        ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
        long startTime = System.currentTimeMillis();

        try (ZipOutputStream zos = new ZipOutputStream(zipOutputStream)) {
            // 设置压缩级别
            zos.setLevel(java.util.zip.Deflater.DEFAULT_COMPRESSION);

            logger.info("开始压缩文件到ZIP，文件数量: {}, ZIP文件名: {}", fileMappings.size(), zipFileName);

            for (Map.Entry<String, String> entry : fileMappings.entrySet()) {
                String ossObjectKey = entry.getKey();
                String zipPath = entry.getValue();

                try {
                    compressSingleFile(ossClient, bucketName, ossObjectKey, zipPath, zos);
                    logger.debug("已添加文件到ZIP: {} -> {}", ossObjectKey, zipPath);
                } catch (Exception e) {
                    logger.error("压缩文件失败: {} -> {}, 错误: {}", ossObjectKey, zipPath, e.getMessage(), e);
                    throw new IOException("压缩文件失败: " + ossObjectKey, e);
                }
            }
        }

        long compressTime = System.currentTimeMillis() - startTime;
        logger.info("文件压缩完成，耗时: {}ms", compressTime);

        // 上传压缩后的ZIP文件到OSS
        ByteArrayInputStream zipInputStream = new ByteArrayInputStream(zipOutputStream.toByteArray());
        ossClient.putObject(bucketName, zipFileName, zipInputStream);

        long totalTime = System.currentTimeMillis() - startTime;
        logger.info("ZIP文件已上传至OSS: {}, 总耗时: {}ms", zipFileName, totalTime);
    }

    /**
     * 将OSS中的多个文件按照指定目录结构压缩成ZIP文件并上传到OSS（支持空文件夹）
     *
     * @param endpoint OSS访问域名
     * @param accessKeyId 访问密钥ID
     * @param accessKeySecret 访问密钥
     * @param bucketName Bucket名称
     * @param fileMappings 文件映射关系：key=OSS对象键, value=ZIP中的相对路径
     * @param emptyFolders 需要在ZIP中创建的空文件夹路径列表（如 "01经济规模附件"）
     * @param zipFileName 生成的ZIP文件名（OSS中的对象键）
     * @throws IOException IO异常
     */
    public static void compressFilesToZip(String endpoint, String accessKeyId,
                                          String accessKeySecret, String bucketName,
                                          Map<String, String> fileMappings,
                                          List<String> emptyFolders, String zipFileName) throws IOException {
        OSS ossClient = null;
        try {
            ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
            compressFilesToZip(ossClient, bucketName, fileMappings, emptyFolders, zipFileName);
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }

    /**
     * 将OSS中的多个文件按照指定目录结构压缩成ZIP文件并上传到OSS（支持空文件夹，使用已存在的OSS客户端）
     *
     * @param ossClient OSS客户端实例
     * @param bucketName Bucket名称
     * @param fileMappings 文件映射关系：key=OSS对象键, value=ZIP中的相对路径
     * @param emptyFolders 需要在ZIP中创建的空文件夹路径列表
     * @param zipFileName 生成的ZIP文件名（OSS中的对象键）
     * @throws IOException IO异常
     */
    public static void compressFilesToZip(OSS ossClient, String bucketName,
                                          Map<String, String> fileMappings,
                                          List<String> emptyFolders, String zipFileName) throws IOException {
        ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
        long startTime = System.currentTimeMillis();

        try (ZipOutputStream zos = new ZipOutputStream(zipOutputStream)) {
            zos.setLevel(java.util.zip.Deflater.DEFAULT_COMPRESSION);

            logger.info("开始压缩文件到ZIP，文件数量: {}, 空文件夹数: {}, ZIP文件名: {}",
                fileMappings.size(), emptyFolders != null ? emptyFolders.size() : 0, zipFileName);

            // 先创建空文件夹条目
            if (emptyFolders != null) {
                for (String folder : emptyFolders) {
                    String folderPath = folder.endsWith("/") ? folder : folder + "/";
                    ZipEntry folderEntry = new ZipEntry(folderPath);
                    folderEntry.setTime(new Date().getTime());
                    zos.putNextEntry(folderEntry);
                    zos.closeEntry();
                    logger.debug("已添加空文件夹到ZIP: {}", folderPath);
                }
            }

            // 再添加文件条目
            for (Map.Entry<String, String> entry : fileMappings.entrySet()) {
                String ossObjectKey = entry.getKey();
                String zipPath = entry.getValue();

                try {
                    compressSingleFile(ossClient, bucketName, ossObjectKey, zipPath, zos);
                    logger.debug("已添加文件到ZIP: {} -> {}", ossObjectKey, zipPath);
                } catch (Exception e) {
                    logger.error("压缩文件失败: {} -> {}, 错误: {}", ossObjectKey, zipPath, e.getMessage(), e);
                    throw new IOException("压缩文件失败: " + ossObjectKey, e);
                }
            }
        }

        long compressTime = System.currentTimeMillis() - startTime;
        logger.info("文件压缩完成，耗时: {}ms", compressTime);

        ByteArrayInputStream zipInputStream = new ByteArrayInputStream(zipOutputStream.toByteArray());
        ossClient.putObject(bucketName, zipFileName, zipInputStream);

        long totalTime = System.currentTimeMillis() - startTime;
        logger.info("ZIP文件已上传至OSS: {}, 总耗时: {}ms", zipFileName, totalTime);
    }

    /**
     * 压缩单个文件到ZIP
     */
    private static void compressSingleFile(OSS ossClient, String bucketName,
                                           String ossObjectKey, String zipPath,
                                           ZipOutputStream zos) throws IOException {
        // 检查OSS对象是否存在
        if (!ossClient.doesObjectExist(bucketName, ossObjectKey)) {
            logger.warn("OSS对象不存在: {}", ossObjectKey);
            throw new FileNotFoundException("OSS对象不存在: " + ossObjectKey);
        }

        OSSObject ossObject = ossClient.getObject(bucketName, ossObjectKey);
        long fileSize = ossObject.getObjectMetadata().getContentLength();

        logger.debug("开始压缩文件: {}, 大小: {} bytes", ossObjectKey, fileSize);

        ZipEntry zipEntry = new ZipEntry(zipPath);
        zipEntry.setTime(new Date().getTime()); // 设置时间戳

        zos.putNextEntry(zipEntry);

        try (InputStream inputStream = ossObject.getObjectContent()) {
            byte[] buffer = new byte[8192];
            int length;
            long totalBytes = 0;
            while ((length = inputStream.read(buffer)) > 0) {
                zos.write(buffer, 0, length);
                totalBytes += length;
            }
            logger.debug("文件压缩完成: {}, 实际读取字节数: {}", ossObjectKey, totalBytes);
        }

        zos.closeEntry();
    }

    /**
     * 按照目录结构自动组织文件压缩
     *
     * @param endpoint OSS访问域名
     * @param accessKeyId 访问密钥ID
     * @param accessKeySecret 访问密钥
     * @param bucketName Bucket名称
     * @param sourceDir OSS源目录
     * @param targetDir ZIP中的目标目录
     * @param zipFileName 生成的ZIP文件名
     * @throws IOException IO异常
     */
    public static void compressDirectoryStructure(String endpoint, String accessKeyId,
                                                  String accessKeySecret, String bucketName,
                                                  String sourceDir, String targetDir, String zipFileName) throws IOException {
        OSS ossClient = null;
        try {
            ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
            compressDirectoryStructure(ossClient, bucketName, sourceDir, targetDir, zipFileName);
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }

    /**
     * 按照目录结构自动组织文件压缩（使用已存在的OSS客户端）
     */
    public static void compressDirectoryStructure(OSS ossClient, String bucketName,
                                                  String sourceDir, String targetDir, String zipFileName) throws IOException {
        Map<String, String> fileMappings = new HashMap<>();

        // 确保sourceDir以/结尾
        if (!sourceDir.endsWith("/")) {
            sourceDir += "/";
        }

        logger.info("开始扫描目录结构: {} -> {}", sourceDir, targetDir);

        // 列出目录下的所有文件
        ObjectListing objectListing = ossClient.listObjects(bucketName, sourceDir);
        int fileCount = 0;

        for (OSSObjectSummary objectSummary : objectListing.getObjectSummaries()) {
            String objectKey = objectSummary.getKey();
            if (!objectKey.endsWith("/")) { // 排除目录
                // 构造ZIP中的路径
                String relativePath = objectKey.substring(sourceDir.length());
                String zipPath = targetDir + (targetDir.endsWith("/") ? "" : "/") + relativePath;

                fileMappings.put(objectKey, zipPath);
                fileCount++;
                logger.debug("发现文件: {} -> {}", objectKey, zipPath);
            }
        }

        logger.info("目录扫描完成，找到 {} 个文件", fileCount);

        compressFilesToZip(ossClient, bucketName, fileMappings, zipFileName);
    }

    /**
     * 支持通配符的文件压缩
     *
     * @param endpoint OSS访问域名
     * @param accessKeyId 访问密钥ID
     * @param accessKeySecret 访问密钥
     * @param bucketName Bucket名称
     * @param patterns 文件模式列表（如 images/*.jpg, documents/*.pdf）
     * @param zipFileName 生成的ZIP文件名
     * @throws IOException IO异常
     */
    public static void compressFilesByPattern(String endpoint, String accessKeyId,
                                              String accessKeySecret, String bucketName,
                                              List<String> patterns, String zipFileName) throws IOException {
        OSS ossClient = null;
        try {
            ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
            compressFilesByPattern(ossClient, bucketName, patterns, zipFileName);
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }

    /**
     * 支持通配符的文件压缩（使用已存在的OSS客户端）
     */
    public static void compressFilesByPattern(OSS ossClient, String bucketName,
                                              List<String> patterns, String zipFileName) throws IOException {
        Map<String, String> fileMappings = new HashMap<>();
        logger.info("开始通配符文件匹配，模式数量: {}", patterns.size());

        for (String pattern : patterns) {
            int matchedCount = 0;
            // 简单的通配符匹配实现
            if (pattern.contains("*")) {
                String prefix = pattern.substring(0, pattern.indexOf('*'));
                logger.debug("匹配模式: {}, 前缀: {}", pattern, prefix);
                ObjectListing objectListing = ossClient.listObjects(bucketName, prefix);

                for (OSSObjectSummary objectSummary : objectListing.getObjectSummaries()) {
                    String objectKey = objectSummary.getKey();
                    if (matchesPattern(objectKey, pattern)) {
                        // 使用原路径作为ZIP中的路径
                        fileMappings.put(objectKey, objectKey);
                        matchedCount++;
                        logger.debug("匹配到文件: {}", objectKey);
                    }
                }
            } else {
                // 精确匹配
                if (ossClient.doesObjectExist(bucketName, pattern)) {
                    fileMappings.put(pattern, pattern);
                    matchedCount++;
                    logger.debug("精确匹配到文件: {}", pattern);
                } else {
                    logger.warn("精确匹配未找到文件: {}", pattern);
                }
            }
            logger.debug("模式 '{}' 匹配到 {} 个文件", pattern, matchedCount);
        }

        logger.info("通配符匹配完成，总共匹配到 {} 个文件", fileMappings.size());

        compressFilesToZip(ossClient, bucketName, fileMappings, zipFileName);
    }

    /**
     * 简单的通配符匹配
     */
    private static boolean matchesPattern(String objectKey, String pattern) {
        if (!pattern.contains("*")) {
            return objectKey.equals(pattern);
        }

        String prefix = pattern.substring(0, pattern.indexOf('*'));
        String suffix = pattern.substring(pattern.indexOf('*') + 1);

        boolean matches = objectKey.startsWith(prefix) && objectKey.endsWith(suffix);
        return matches;
    }

    /**
     * 构建文件映射关系的便捷方法
     *
     * @param mappings 键值对数组，偶数索引为OSS对象键，奇数索引为ZIP中的路径
     * @return 文件映射关系Map
     */
    public static Map<String, String> buildFileMappings(String... mappings) {
        if (mappings.length % 2 != 0) {
            throw new IllegalArgumentException("参数数量必须为偶数");
        }

        Map<String, String> fileMappings = new HashMap<>();
        for (int i = 0; i < mappings.length; i += 2) {
            fileMappings.put(mappings[i], mappings[i + 1]);
        }

        logger.debug("构建文件映射关系，映射数量: {}", fileMappings.size());
        return fileMappings;
    }

    /**
     * 从ZIP文件创建下载链接
     *
     * @param endpoint OSS访问域名
     * @param bucketName Bucket名称
     * @param zipFileName ZIP文件名
     * @param expiration 过期时间（秒）
     * @return 临时下载链接
     */
    public static String generateDownloadUrl(String endpoint, String accessKeyId, String accessKeySecret,
                                             String bucketName, String zipFileName, int expiration) {
        OSS ossClient = null;
        try {
            ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
            Date expirationTime = new Date(new Date().getTime() + expiration * 1000);
            String downloadUrl = ossClient.generatePresignedUrl(bucketName, zipFileName, expirationTime).toString();
            logger.info("生成ZIP文件下载链接: {}, 有效期: {}秒", zipFileName, expiration);
            return downloadUrl;
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }
}
