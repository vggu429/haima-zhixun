package com.ilive.train.base.utils;

import cn.hutool.core.collection.CollUtil;
import org.apache.commons.httpclient.*;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.methods.RequestEntity;
import org.apache.commons.httpclient.methods.StringRequestEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.List;
import java.util.Map;


public class HttpUtil {

    private static final Logger logger = LoggerFactory.getLogger(HttpUtil.class);

    private static MultiThreadedHttpConnectionManager manager = null;

    private static HttpClient client = null;


    private static void createClient() {
        if (client == null) {
            if (manager == null) {
                manager = new MultiThreadedHttpConnectionManager();
            }
            client = new HttpClient(manager);
        }
    }

    public static String get(String url, Map<String, String> header) throws HttpException, IOException {
        createClient();
        HttpMethod method = new GetMethod(url);

        if (CollUtil.isNotEmpty(header)) {
            header.forEach((k, v) -> {
                method.setRequestHeader(k, v);
            });

        }

        client.executeMethod(method);
        //打印状态码
        logger.info(url);
        System.out.println(method.getStatusLine().toString());
        System.out.println(method.getResponseBodyAsString());
//		String result = method.getResponseBodyAsString();
        byte[] responseBody = method.getResponseBody();

        String result = new String(responseBody, "UTF-8");
        //释放连接
        method.releaseConnection();
        return result;

    }

    public static String postParam(String url, List<NameValuePair> params) throws HttpException, IOException {
        createClient();
        PostMethod method = new PostMethod(url);
//		method.addRequestHeader("Content-type","application/json; charset=UTF-8");
        method.setRequestHeader("Accept" , "application/json");
        method.setRequestBody(params.toArray(new NameValuePair[0]));
        client.executeMethod(method);
        //打印状态码
        logger.info(url);
        logger.info(method.getStatusLine().toString());
        logger.info(method.getResponseBodyAsString());
        String result = method.getResponseBodyAsString();
        //释放连接
        method.releaseConnection();
        return result;
    }

    public static String postJson(String url, String jsonStr, Map<String, String> header) throws HttpException, IOException {
        createClient();
        PostMethod method = new PostMethod(url);
        if (CollUtil.isNotEmpty(header)) {
            header.forEach((k, v) -> {
                method.setRequestHeader(k, v);
            });
        }
        method.setRequestHeader("Content-type" , "application/json; charset=UTF-8");
        method.setRequestHeader("Accept" , "application/json");
        RequestEntity entity = new StringRequestEntity(jsonStr, "application/json; charset=UTF-8" , "UTF-8");
        method.setRequestEntity(entity);
        client.executeMethod(method);
        //打印状态码
        logger.info(url);
        System.out.println(method.getStatusLine().toString());
        byte[] responseBody = method.getResponseBody();

        String result = new String(responseBody, "UTF-8");

        System.out.println(url + "返回结果集++++" + result);
        logger.info(result);
//		String result = method.getResponseBodyAsString();
        //释放连接
        method.releaseConnection();
        return result;
    }


}
