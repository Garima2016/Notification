package com.shopsphare.notification.controller;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Controller;

@Controller
public class OrderNotificationController {
    @Async
    @MessageMapping("/order/status") // Endpoint to receive updates
    @SendTo("/topic/order") // Broadcast updates to all subscribers
    public OrderUpdate sendOrderUpdate(OrderUpdate orderUpdate) {
        // Simulate order status update processing
        return orderUpdate;
    }
}
