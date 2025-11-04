package com.springboot.mqproducer.produce;

import com.springboot.mqcommon.constant.RocketMQConstant;
import com.springboot.mqcommon.entity.MessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
public class NormalMessageProducer {
    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    /**
     * 发送普通消息
     */
    public SendResult sendNormalMessage(String content, String userId) {
        MessageDTO message = MessageDTO.builder()
                .messageId(UUID.randomUUID().toString())
                .content(content)
                .userId(userId)
                .timestamp(System.currentTimeMillis())
                .build();

        SendResult sendResult = rocketMQTemplate.syncSend(
                RocketMQConstant.NORMAL_TOPIC,
                message
        );

        log.info("发送普通消息成功: {}", sendResult);
        return sendResult;
    }

    /**
     * 发送有序消息
     */
    public SendResult sendOrderlyMessage(String content, String userId, String orderId) {
        MessageDTO message = MessageDTO.builder()
                .messageId(UUID.randomUUID().toString())
                .content(content)
                .userId(userId)
                .orderId(orderId)
                .timestamp(System.currentTimeMillis())
                .build();

        // 相同orderId的消息会发送到同一个队列，保证有序性
        SendResult sendResult = rocketMQTemplate.syncSendOrderly(
                RocketMQConstant.ORDER_TOPIC,
                message,
                orderId
        );

        log.info("发送有序消息成功: {}", sendResult);
        return sendResult;
    }
}
