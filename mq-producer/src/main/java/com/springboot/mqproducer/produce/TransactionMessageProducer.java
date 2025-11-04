package com.springboot.mqproducer.produce;

import com.springboot.mqcommon.constant.RocketMQConstant;
import com.springboot.mqcommon.entity.MessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
public class TransactionMessageProducer {

    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    /**
     * 发送事务消息
     */
    public SendResult sendTransactionMessage(String content, String userId, String orderId) {
        MessageDTO messageDTO = MessageDTO.builder()
                .messageId(UUID.randomUUID().toString())
                .content(content)
                .userId(userId)
                .orderId(orderId)
                .timestamp(System.currentTimeMillis())
                .build();

        Message<MessageDTO> message = MessageBuilder
                .withPayload(messageDTO)
                .build();

        // 发送事务消息
        SendResult sendResult = rocketMQTemplate.sendMessageInTransaction(
                RocketMQConstant.TRANSACTION_TOPIC,
                message,
                orderId  // 传递订单ID作为本地事务参数
        );

        log.info("发送事务消息结果: {}", sendResult);
        return sendResult;
    }
}
