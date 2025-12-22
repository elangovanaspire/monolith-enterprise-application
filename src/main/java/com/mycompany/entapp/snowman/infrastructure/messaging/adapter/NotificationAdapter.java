package com.mycompany.entapp.snowman.infrastructure.messaging.adapter;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class NotificationAdapter {

    private final JmsTemplate jmsTemplate;

    public NotificationAdapter(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendNotification(Serializable object) {
        jmsTemplate.convertAndSend(object);
    }
}
