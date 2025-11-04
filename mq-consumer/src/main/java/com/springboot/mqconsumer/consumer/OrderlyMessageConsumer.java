package com.springboot.mqconsumer.consumer;

import com.springboot.mqcommon.constant.RocketMQConstant;
import com.springboot.mqcommon.entity.MessageDTO;
import com.springboot.mqconsumer.service.MessageIdService;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.ConsumeMode;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RocketMQMessageListener(
        topic = RocketMQConstant.ORDER_TOPIC,
        consumerGroup = RocketMQConstant.ORDER_CONSUMER_GROUP,
        consumeMode = ConsumeMode.ORDERLY  // 有序消费模式
)
public class OrderlyMessageConsumer implements RocketMQListener<MessageDTO> {

    @Autowired
    private MessageIdService messageIdService;

    @Override
    public void onMessage(MessageDTO message) {
        // 幂等处理
        if (messageIdService.isMessageProcessed(message.getMessageId())) {
            log.info("有序消息已处理，忽略重复消费: {}", message.getMessageId());
            return;
        }

        try {
            // 处理有序消息
            log.info("消费有序消息，订单ID: {}, 消息内容: {}", message.getOrderId(), message);

            // 模拟业务处理
            Thread.sleep(1000);

            // 标记为已处理
            messageIdService.markMessageProcessed(message.getMessageId());
            log.info("有序消息处理完成: {}", message.getMessageId());
        } catch (Exception e) {
            log.error("有序消息处理异常", e);
            // 有序消息消费失败会重试
            throw new RuntimeException("有序消息处理失败", e);
        }
    }
}
