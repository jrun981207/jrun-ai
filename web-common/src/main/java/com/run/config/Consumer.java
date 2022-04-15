package com.run.config;

import com.run.websocket.WebSocketServer;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(topic = "first-topic",consumerGroup = "my-consumer-group")
public class Consumer implements RocketMQListener<String> {
    @Autowired
    private WebSocketServer socketServer;
    @Override
    public void onMessage(String message) {
        socketServer.batchSendInfo(message);
    }
}