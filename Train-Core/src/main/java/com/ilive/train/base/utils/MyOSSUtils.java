package com.ilive.train.base.utils;


import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.ilive.train.config.ApplicationProperties;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Instant;

@Data
@Component
public class MyOSSUtils {

    @Autowired
    private ApplicationProperties properties;


    public OSS ossConfig() {

        return new OSSClientBuilder().build(properties.getOss().getEndpoint(), properties.getOss().getAccessKeyId(), properties.getOss().getAccessKeySecret());
    }


    public String upLoad(String path,String url,String fileImg){

        try {
            URL imageUrl = new URL(url);
            HttpURLConnection conn = (HttpURLConnection) imageUrl.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(10 * 1000);
            InputStream inputStream = conn.getInputStream();
            OSS ossClient = ossConfig();

            String objectName =path+ Instant.now().toEpochMilli() +fileImg ;
            ossClient.putObject(properties.getOss().getBucketName(), objectName, inputStream);
            // 关闭OSSClient。
            ossClient.shutdown();
            return "https://intervene.oss.sugrq.com/" + objectName;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
