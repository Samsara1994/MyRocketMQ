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
        topic = RocketMQConstant.NORMAL_TOPIC,
        consumerGroup = RocketMQConstant.NORMAL_CONSUMER_GROUP
)
public class NormalMessageConsumer implements RocketMQListener<MessageDTO> {

    @Autowired
    private MessageIdService messageIdService;

    @Override
    public void onMessage(MessageDTO message) {
        // 1. 幂等处理，防止重复消费
        if (messageIdService.isMessageProcessed(message.getMessageId())) {
            log.info("普通消息已处理，忽略重复消费: {}", message.getMessageId());
            return;
        }

        try {
            // 2. 处理消息
            log.info("消费普通消息: {}", message);

            // 模拟业务处理
            Thread.sleep(1000);

            // 3. 标记消息为已处理
            messageIdService.markMessageProcessed(message.getMessageId());
            log.info("普通消息处理完成: {}", message.getMessageId());
        } catch (Exception e) {
            log.error("普通消息处理异常", e);
            // 抛出异常让RocketMQ进行重试
            throw new RuntimeException("普通消息处理失败", e);
        }
    }
}