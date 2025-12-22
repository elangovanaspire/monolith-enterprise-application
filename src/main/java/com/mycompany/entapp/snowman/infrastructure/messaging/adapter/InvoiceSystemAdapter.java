package com.mycompany.entapp.snowman.infrastructure.messaging.adapter;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessageCreator;
import org.springframework.stereotype.Component;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.ObjectMessage;
import jakarta.jms.Session;

import java.io.Serializable;

@Component
public class InvoiceSystemAdapter {

    private final JmsTemplate jmsTemplate;

    public InvoiceSystemAdapter(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendInvoice(Serializable object) {
        jmsTemplate.send(session -> {
            ObjectMessage message = session.createObjectMessage(object);
            return message;
        });
    }
}
