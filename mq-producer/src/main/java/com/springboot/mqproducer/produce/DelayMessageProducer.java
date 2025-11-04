package com.springboot.mqproducer.produce;

import com.springboot.mqcommon.constant.RocketMQConstant;
import com.springboot.mqcommon.entity.MessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
public class DelayMessageProducer {

    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    /**
     * 发送延迟消息
     */
    public SendResult sendDelayMessage(String content, String userId, int delayLevel) {
        MessageDTO message = MessageDTO.builder()
                .messageId(UUID.randomUUID().toString())
                .content(content)
                .userId(userId)
                .timestamp(System.currentTimeMillis())
                .build();

        // 发送延迟消息
        SendResult sendResult = rocketMQTemplate.syncSend(
                RocketMQConstant.DELAY_TOPIC,
                MessageBuilder.withPayload(message).build(),
                3000,
                delayLevel
        );

        log.info("发送延迟消息成功: {}", sendResult);
        return sendResult;
    }
}
