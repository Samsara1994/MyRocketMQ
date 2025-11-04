package com.springboot.mqproducer.transaction;

import com.springboot.mqcommon.entity.MessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQTransactionListener;
import org.apache.rocketmq.spring.core.RocketMQLocalTransactionListener;
import org.apache.rocketmq.spring.core.RocketMQLocalTransactionState;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RocketMQTransactionListener
public class OrderTransactionListener implements RocketMQLocalTransactionListener {

    /**
     * 执行本地事务
     */
    @Override
    public RocketMQLocalTransactionState executeLocalTransaction(Message msg, Object arg) {
        try {
            MessageDTO message = (MessageDTO) msg.getPayload();
            String orderId = (String) arg;

            log.info("执行本地事务，订单ID: {}", orderId);

            // 模拟执行本地事务（如创建订单）
            boolean isSuccess = processOrder(orderId, message);

            if (isSuccess) {
                return RocketMQLocalTransactionState.COMMIT;
            } else {
                return RocketMQLocalTransactionState.ROLLBACK;
            }
        } catch (Exception e) {
            log.error("本地事务执行异常", e);
            return RocketMQLocalTransactionState.UNKNOWN;
        }
    }

    /**
     * 本地事务回查
     */
    @Override
    public RocketMQLocalTransactionState checkLocalTransaction(Message msg) {
        MessageDTO message = (MessageDTO) msg.getPayload();
        log.info("回查本地事务，消息ID: {}, 订单ID: {}", message.getMessageId(), message.getOrderId());

        // 模拟检查本地事务状态
        boolean isOrderCompleted = checkOrderStatus(message.getOrderId());

        if (isOrderCompleted) {
            return RocketMQLocalTransactionState.COMMIT;
        } else {
            return RocketMQLocalTransactionState.ROLLBACK;
        }
    }

    /**
     * 模拟处理订单
     */
    private boolean processOrder(String orderId, MessageDTO message) {
        // 实际项目中这里会执行创建订单等数据库操作
        log.info("处理订单: {}", orderId);
        return true; // 模拟成功
    }

    /**
     * 模拟检查订单状态
     */
    private boolean checkOrderStatus(String orderId) {
        // 实际项目中这里会查询数据库检查订单状态
        log.info("检查订单状态: {}", orderId);
        return true; // 模拟订单已成功创建
    }
}
