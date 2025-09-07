package com.ace.emailsender.listerner;

import com.ace.emailsender.dto.SendOrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedListener {

    @EventListener
    public void OrderCreatedListener(SendOrderCreatedEvent orderCreatedEvent) {
        System.out.println("Processing order with Id: "+ orderCreatedEvent.getOrderId() + "amount: "+ orderCreatedEvent.getAmount());
    }
}
