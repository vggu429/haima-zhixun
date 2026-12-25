package com.ilive.train.mq;

import com.alibaba.fastjson.JSONObject;

import com.ilive.common.mq.constant.UserOperationConstant;
import com.ilive.common.mq.domain.BaseMessage;
import com.ilive.common.mq.domain.UserStausChangeMsg;
import com.ilive.common.mq.enums.UserTypeEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class MqConsumer {

    @Autowired
    private MqBindings mqBindings;
    private Logger logger = LoggerFactory.getLogger(getClass());

    @StreamListener(MqBindings.STATUSCHANGE_IN_0)
    public void userStausChange1(@Payload BaseMessage message) {
        long startTime = System.currentTimeMillis();
        logger.info("MQ-用户禁用、启用、注销操作，messageId={}" , message.getMsgId());
        logger.info("[userStausChange][线程编号:{} 消息内容：{}]" , Thread.currentThread().getId(), JSONObject.toJSONString(message));
        try {
            if (message.getData() == null) {
                logger.info("消息体无内容");
                return;
            }
            UserStausChangeMsg userStausChangeMsg = JSONObject.parseObject(JSONObject.toJSONString(message.getData()), UserStausChangeMsg.class);
            if (userStausChangeMsg == null) {
                return;
            }
            if (UserTypeEnum.BUSER.getCode().equals(userStausChangeMsg.getUserType())) {
                logger.info("执行BUSER用户删除操作");
            } else if (UserTypeEnum.CUSER.getCode().equals(userStausChangeMsg.getUserType())) {
                logger.info("执行CUSER操作");
                if (UserOperationConstant.DEL.equals(userStausChangeMsg.getOperationType())) {
                    logger.info("执行CUSER用户删除操作");
                    if (true) {
                        logger.info("执行删除患者操作成功userid={}", userStausChangeMsg.getId());
                    } else {
                        logger.info("执行删除患者操作失败userid={}", userStausChangeMsg.getId());
                    }
                }
            }
        } catch (Exception e) {
            logger.info("MQ-用户禁用、启用操作 - 消费异常，{}" , e);
        } finally {
            long endTime = System.currentTimeMillis();
            logger.info("MQ-用户禁用、启用操作=============结束===========耗时：{}毫秒========" , endTime - startTime);
        }

    }

}
