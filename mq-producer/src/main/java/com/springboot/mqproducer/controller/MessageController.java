package com.springboot.mqproducer.controller;

import com.springboot.mqproducer.produce.DelayMessageProducer;
import com.springboot.mqproducer.produce.NormalMessageProducer;
import com.springboot.mqproducer.produce.TransactionMessageProducer;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class MessageController {

    @Autowired
    private NormalMessageProducer normalMessageProducer;

    @Autowired
    private DelayMessageProducer delayMessageProducer;

    @Autowired
    private TransactionMessageProducer transactionMessageProducer;

    /**
     * 发送普通消息
     */
    @GetMapping("/sendNormal")
    public String sendNormalMessage(
            @RequestParam String content,
            @RequestParam String userId) {
        SendResult result = normalMessageProducer.sendNormalMessage(content, userId);
        return "发送普通消息成功: " + result.getMsgId();
    }

    /**
     * 发送有序消息
     */
    @GetMapping("/sendOrderly")
    public String sendOrderlyMessage(
            @RequestParam String content,
            @RequestParam String userId,
            @RequestParam String orderId) {
        SendResult result = normalMessageProducer.sendOrderlyMessage(content, userId, orderId);
        return "发送有序消息成功: " + result.getMsgId();
    }

    /**
     * 发送延迟消息
     */
    @GetMapping("/sendDelay")
    public String sendDelayMessage(
            @RequestParam String content,
            @RequestParam String userId,
            @RequestParam(defaultValue = "3") int delayLevel) {
        SendResult result = delayMessageProducer.sendDelayMessage(content, userId, delayLevel);
        return "发送延迟消息成功: " + result.getMsgId();
    }

    /**
     * 发送事务消息
     */
    @GetMapping("/sendTransaction")
    public String sendTransactionMessage(
            @RequestParam String content,
            @RequestParam String userId,
            @RequestParam String orderId) {
        SendResult result = transactionMessageProducer.sendTransactionMessage(content, userId, orderId);
        return "发送事务消息成功: " + result.getMsgId();
    }

    @GetMapping("/test")
    public String test() {
        return "发送消息成功: ";
    }
}
