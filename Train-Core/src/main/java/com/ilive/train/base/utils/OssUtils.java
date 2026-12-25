package com.ilive.train.base.utils;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.OSSObject;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectRequest;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * 阿里云OSS操作工具类
 */
@Slf4j
public class OssUtils {

    /**
     * 上传文件到OSS
     * @param fileBytes 文件字节数组
     * @param endpoint OSS端点
     * @param accessKeyId 访问密钥ID
     * @param accessKeySecret 访问密钥Secret
     * @param bucketName Bucket名称
     * @param objectName 对象名称
     */
    public static void uploadToOss(byte[] fileBytes, String endpoint, String accessKeyId,
                                   String accessKeySecret, String bucketName, String objectName) {
        OSS ossClient = null;
        try {
            ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);

            PutObjectRequest putObjectRequest = new PutObjectRequest(
                bucketName,
                objectName,
                new ByteArrayInputStream(fileBytes)
            );

            // 设置文件元信息
            ObjectMetadata metadata = new ObjectMetadata();
            metadata.setContentType(getContentType(objectName));
            metadata.setContentLength(fileBytes.length);
            putObjectRequest.setMetadata(metadata);

            ossClient.putObject(putObjectRequest);
            log.info("文件上传成功: {} -> {}", bucketName, objectName);

        } catch (Exception e) {
            log.error("文件上传失败: {} -> {}", bucketName, objectName, e);
            throw new RuntimeException("文件上传失败", e);
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }

    /**
     * 上传Excel文件到OSS
     * @param excelBytes Excel字节数组
     * @param endpoint OSS端点
     * @param accessKeyId 访问密钥ID
     * @param accessKeySecret 访问密钥Secret
     * @param bucketName Bucket名称
     * @param fileName 文件名
     * @return 文件访问URL
     */
    public static String uploadExcel(byte[] excelBytes, String endpoint, String accessKeyId,
                                     String accessKeySecret, String bucketName, String fileName) {
        String objectName = "train/" + fileName;
        uploadToOss(excelBytes, endpoint, accessKeyId, accessKeySecret, bucketName, objectName);
        return generateFileUrl(endpoint, bucketName, objectName);
    }

    /**
     * 批量上传文件并打包成ZIP
     * @param files 文件映射 (文件名 -> 字节数组)
     * @param zipFileName ZIP文件名
     * @param endpoint OSS端点
     * @param accessKeyId 访问密钥ID
     * @param accessKeySecret 访问密钥Secret
     * @param bucketName Bucket名称
     * @return ZIP文件访问URL
     */
    public static String batchUploadAndZip(Map<String, byte[]> files, String zipFileName,
                                           String endpoint, String accessKeyId, String accessKeySecret,
                                           String bucketName) {
        try {
            // 创建ZIP文件
            byte[] zipBytes = createZipFromFiles(files);

            // 上传ZIP到OSS
            String objectName = "zip/" + zipFileName;
            uploadToOss(zipBytes, endpoint, accessKeyId, accessKeySecret, bucketName, objectName);

            return generateFileUrl(endpoint, bucketName, objectName);

        } catch (Exception e) {
            log.error("批量上传并打包ZIP失败", e);
            throw new RuntimeException("批量上传失败", e);
        }
    }

    /**
     * 生成文件访问URL
     */
    public static String generateFileUrl(String endpoint, String bucketName, String objectName) {
        return String.format("https://%s.%s/%s", bucketName, endpoint, objectName);
    }

    /**
     * 根据文件名获取Content-Type
     */
    private static String getContentType(String fileName) {
        if (fileName.toLowerCase().endsWith(".xlsx")) {
            return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
        } else if (fileName.toLowerCase().endsWith(".xls")) {
            return "application/vnd.ms-excel";
        } else if (fileName.toLowerCase().endsWith(".zip")) {
            return "application/zip";
        } else {
            return "application/octet-stream";
        }
    }

    /**
     * 从文件创建ZIP
     */
    private static byte[] createZipFromFiles(Map<String, byte[]> files) throws IOException {
        ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
        ZipOutputStream zipOut = new ZipOutputStream(zipOutputStream);

        for (Map.Entry<String, byte[]> entry : files.entrySet()) {
            ZipEntry zipEntry = new ZipEntry(entry.getKey());
            zipOut.putNextEntry(zipEntry);
            zipOut.write(entry.getValue());
            zipOut.closeEntry();
        }

        zipOut.finish();
        zipOut.close();

        return zipOutputStream.toByteArray();
    }



    /**
     * 从OSS下载文件内容为字节数组
     *
     * @param endpoint        OSS端点
     * @param accessKeyId     访问密钥ID
     * @param accessKeySecret 访问密钥Secret
     * @param bucketName      Bucket名称
     * @param objectName      对象名称（即文件路径）
     * @return 文件的字节数组
     */
    public static byte[] downloadFromOss(String endpoint, String accessKeyId,
                                         String accessKeySecret, String bucketName, String objectName) {
        OSS ossClient = null;
        try {
            ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);

            // 获取文件对象
            OSSObject ossObject = ossClient.getObject(bucketName, objectName);

            // 将输入流转换为字节数组
            try (ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {
                int nRead;
                byte[] data = new byte[1024];
                while ((nRead = ossObject.getObjectContent().read(data, 0, data.length)) != -1) {
                    buffer.write(data, 0, nRead);
                }
                buffer.flush();
                return buffer.toByteArray();
            }

        } catch (Exception e) {
            log.error("文件下载失败: {} -> {}", bucketName, objectName, e);
            throw new RuntimeException("文件下载失败", e);
        } finally {
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }

    /**
     * 移除URL中的指定前缀
     *
     * @param url 原始URL
     * @return 移除前缀后的URL
     */
    public static String removePrefix(String url) {
        String PREFIX_TO_REMOVE = "https://test-train-large.oss-cn-hangzhou.aliyuncs.com/";
        if (url == null || !url.startsWith(PREFIX_TO_REMOVE)) {
            return url; // 如果URL为null或不以指定前缀开头，则直接返回原URL
        }
        return url.substring(PREFIX_TO_REMOVE.length());
    }


    /**
     * 获取文件名
     * @param url
     * @return
     */
    public static String getFileNameFromUrl(String url) {
        if (url == null || url.isEmpty()) {
            return null;
        }

        // 找到最后一个斜杠的位置
        int lastSlashIndex = url.lastIndexOf('/');
        if (lastSlashIndex == -1) {
            return url;
        }

        // 返回斜杠后面的部分
        return url.substring(lastSlashIndex + 1);
    }

}
