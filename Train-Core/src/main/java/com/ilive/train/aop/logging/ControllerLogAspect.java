package com.ilive.train.aop.logging;

import com.alibaba.fastjson.JSON;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.UUID;

/**
 * @author lec
 */
@Aspect
@Order(5)
@Component
public class ControllerLogAspect {
    private final Logger logger = LoggerFactory.getLogger(ControllerLogAspect.class);

    @Pointcut("execution(public * com.ilive.train.controller..*.*(..))"  +
        "&& !execution(* com.ilive.train.controller..*.upload*(..)) ")
    public void controllerLog() {
    }

    private Long timeCost = 0L;
    private String id = "";

    @Before("controllerLog()")
    public void doBefore(JoinPoint joinPoint) throws Throwable {
        id = UUID.randomUUID().toString().replaceAll("-" , "");
        timeCost = System.currentTimeMillis();
        // 接收到请求，记录请求内容
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();

        // 记录下请求内容
        StringBuilder req = new StringBuilder("\n================== 请求信息-ID:" + id + "===================\n");
        req.append("请求URL : " + request.getRequestURL() + "\n");
        req.append("请求IP : " + request.getRemoteAddr() + "\n");
        req.append("请求方法 : " + request.getMethod() + "\n");

        // 获取参数, 只取自定义的参数, 自带的HttpServletRequest, HttpServletResponse不管
        if (joinPoint.getArgs().length > 0) {
            for (Object o : joinPoint.getArgs()) {
                if (o instanceof HttpServletRequest || o instanceof HttpServletResponse) {
                    continue;
                }
                // MultipartFile 无法被 fastjson 序列化，跳过，改为打印文件基本信息
                if (o instanceof MultipartFile) {
                    MultipartFile mf = (MultipartFile) o;
                    req.append("请求参数(文件) : originalFilename=" + mf.getOriginalFilename()
                        + ", size=" + mf.getSize() + "\n");
                    continue;
                }
                req.append("请求参数 : " + JSON.toJSONString(o) + "\n");
            }
        }
        req.append("================== 请求信息 ======================================================\n");
        logger.info(req.toString());
    }

    @AfterReturning(returning = "ret" , pointcut = "controllerLog()")
    public void doAfterReturning(Object ret) throws Throwable {
        // 处理完请求，返回内容
        StringBuilder res = new StringBuilder("\n================== 返回信息-ID:" + id + "===================\n");
        res.append("返回 : " + JSON.toJSONString(ret) + "\n");
        res.append("耗时 : " + (System.currentTimeMillis() - timeCost) + "毫秒\n");
        res.append("================== 返回信息 ======================================================\n");
        logger.info(res.toString());
    }
}
