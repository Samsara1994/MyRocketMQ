package com.springboot.mqconsumer.service.impl;

import com.springboot.mqconsumer.service.MessageIdService;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class MessageIdServiceImpl implements MessageIdService {
    // 实际项目中可以用Redis或数据库存储
    private final Set<String> processedMessageIds = ConcurrentHashMap.newKeySet();

    @Override
    public boolean isMessageProcessed(String messageId) {
        return processedMessageIds.contains(messageId);
    }

    @Override
    public void markMessageProcessed(String messageId) {
        processedMessageIds.add(messageId);
    }
}
