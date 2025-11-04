package com.springboot.mqconsumer.service;

public interface MessageIdService {
    /**
     * 检查消息是否已处理
     */
    boolean isMessageProcessed(String messageId);

    /**
     * 标记消息为已处理
     */
    void markMessageProcessed(String messageId);
}
