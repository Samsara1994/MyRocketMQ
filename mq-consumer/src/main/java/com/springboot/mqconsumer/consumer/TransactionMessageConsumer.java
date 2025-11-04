package com.springboot.mqconsumer.consumer;

import com.springboot.mqcommon.constant.RocketMQConstant;
import com.springboot.mqcommon.entity.MessageDTO;
import com.springboot.mqconsumer.service.MessageIdService;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RocketMQMessageListener(
        topic = RocketMQConstant.TRANSACTION_TOPIC,
        consumerGroup = RocketMQConstant.TRANSACTION_CONSUMER_GROUP
)
public class TransactionMessageConsumer implements RocketMQListener<MessageDTO> {

    @Autowired
    private MessageIdService messageIdService;

    @Override
    public void onMessage(MessageDTO message) {
        // 幂等处理
        if (messageIdService.isMessageProcessed(message.getMessageId())) {
            log.info("事务消息已处理，忽略重复消费: {}", message.getMessageId());
            return;
        }

        try {
            // 处理事务消息
            log.info("消费事务消息: {}", message);

            // 模拟业务处理
            Thread.sleep(1000);

            // 标记为已处理
            messageIdService.markMessageProcessed(message.getMessageId());
            log.info("事务消息处理完成: {}", message.getMessageId());
        } catch (Exception e) {
            log.error("事务消息处理异常", e);
            throw new RuntimeException("事务消息处理失败", e);
        }
    }
}
