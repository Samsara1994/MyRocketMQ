package com.springboot.mqcommon.constant;

public class RocketMQConstant {
    // 主题名称
    public static final String NORMAL_TOPIC = "normal-message-topic";
    public static final String TRANSACTION_TOPIC = "transaction-message-topic";
    public static final String DELAY_TOPIC = "delay-message-topic";
    public static final String ORDER_TOPIC = "order-message-topic";

    // 消费组名称
    public static final String NORMAL_CONSUMER_GROUP = "normal-consumer-group";
    public static final String TRANSACTION_CONSUMER_GROUP = "transaction-consumer-group";
    public static final String DELAY_CONSUMER_GROUP = "delay-consumer-group";
    public static final String ORDER_CONSUMER_GROUP = "order-consumer-group";

    // 生产者组名称
    public static final String PRODUCER_GROUP = "demo-producer-group";

    // 延迟级别 (1s 5s 10s 30s 1m 2m 3m 4m 5m 6m 7m 8m 9m 10m 20m 30m 1h 2h)
    public static final int DELAY_LEVEL_1S = 1;
    public static final int DELAY_LEVEL_5S = 2;
    public static final int DELAY_LEVEL_10S = 3;
    public static final int DELAY_LEVEL_30S = 4;
    public static final int DELAY_LEVEL_1M = 5;
}