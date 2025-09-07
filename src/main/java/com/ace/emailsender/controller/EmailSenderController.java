package com.ace.emailsender.controller;

import com.ace.emailsender.dto.EmailMessage;
import com.ace.emailsender.dto.OrderRequest;
import com.ace.emailsender.dto.SendOrderCreatedEvent;
import com.ace.emailsender.service.EmailSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmailSenderController {
    @Autowired
    private EmailSenderService emailSenderService;
    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @PostMapping("send-email")
    public ResponseEntity<String> sendEmail(@RequestBody EmailMessage emailMessage){
        emailSenderService.sendEmail(emailMessage.to(), emailMessage.subject(), emailMessage.message());
        return  ResponseEntity.ok("Email Sent Successfully");
    }

    @PostMapping("order")
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest payload) {
        this.eventPublisher.publishEvent(new SendOrderCreatedEvent(payload.orderId(), payload.amount()));
        return ResponseEntity.ok("Order created successfully");
    }
}
