package com.mycompany.entapp.snowman.infrastructure.messaging.adapter;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationAdapter {

    private final JmsTemplate jmsTemplate;

    public NotificationAdapter(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendNotification(Object notification) {
        jmsTemplate.convertAndSend("notification.queue", notification);
    }
}
