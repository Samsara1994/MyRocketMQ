package com.springboot.mqcommon.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String messageId;  // 消息唯一ID，用于幂等处理
    private String content;    // 消息内容
    private String userId;     // 用户ID
    private String orderId;    // 订单ID，用于有序消息
    private long timestamp;    // 时间戳
}
