package com.run.config;

import com.run.websocket.WebSocketServer;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queuesToDeclare = @Queue("rabbit"))
public class Consumer {
    @Autowired
    private WebSocketServer socketServer;

    @RabbitHandler
    public void receiveMsg(String message) {
        // socketServer.batchSendInfo(message);
    }
}
