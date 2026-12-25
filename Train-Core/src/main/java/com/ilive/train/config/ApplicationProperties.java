package com.ilive.train.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Instant;

/**
 * Properties specific to Sample.
 * <p>
 * Properties are configured in the {@code application.yml} file.
 * See {@link io.github.jhipster.config.JHipsterProperties} for a good example.
 */
@ConfigurationProperties(prefix = "application" , ignoreUnknownFields = false)
public class ApplicationProperties {

    private String code;

    private ImInfo imInfo;

    private Oss oss;


    public Oss getOss() {
        return oss;
    }

    public void setOss(Oss oss) {
        this.oss = oss;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public ImInfo getImInfo() {
        return imInfo;
    }

    public void setImInfo(ImInfo imInfo) {
        this.imInfo = imInfo;
    }

    public static class ImInfo {

        private String groupFaceImg;

        private String buserFaceImg;

        private String cuserFaceImg;

        private String token;


        public String getBuserFaceImg() {
            return buserFaceImg;
        }

        public void setBuserFaceImg(String buserFaceImg) {
            this.buserFaceImg = buserFaceImg;
        }

        public String getCuserFaceImg() {
            return cuserFaceImg;
        }

        public void setCuserFaceImg(String cuserFaceImg) {
            this.cuserFaceImg = cuserFaceImg;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getGroupFaceImg() {
            return groupFaceImg;
        }

        public void setGroupFaceImg(String groupFaceImg) {
            this.groupFaceImg = groupFaceImg;
        }
    }


    public static class Oss {

        //todo 这些配置应该去basic的数据库拿的
        String endpoint = "http://oss-cn-chengdu.aliyuncs.com";
        // 阿里云账号AccessKey拥有所有API的访问权限，风险很高。强烈建议您创建并使用RAM用户进行API访问或日常运维，请登录RAM控制台创建RAM用户。
        // 真实 AK/SK 由配置或数据库注入，请勿在源码中填写；本地缺失时 OSS 相关功能不可用，不影响主流程
        String accessKeyId = "";
        String accessKeySecret = "";
        // 填写Bucket名称，例如examplebucket。
        String bucketName = "sugrq-production-images";
        // 填写Object完整路径，完整路径中不能包含Bucket名称，例如exampledir/exampleobject.txt。
        String objectName = "images/course/grennPathQrcode" + Instant.now().toEpochMilli() + ".png";

        public String getEndpoint() {
            return endpoint;
        }

        public void setEndpoint(String endpoint) {
            this.endpoint = endpoint;
        }

        public String getAccessKeyId() {
            return accessKeyId;
        }

        public void setAccessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
        }

        public String getAccessKeySecret() {
            return accessKeySecret;
        }

        public void setAccessKeySecret(String accessKeySecret) {
            this.accessKeySecret = accessKeySecret;
        }

        public String getBucketName() {
            return bucketName;
        }

        public void setBucketName(String bucketName) {
            this.bucketName = bucketName;
        }

        public String getObjectName() {
            return objectName;
        }

        public void setObjectName(String objectName) {
            this.objectName = objectName;
        }
    }


}
