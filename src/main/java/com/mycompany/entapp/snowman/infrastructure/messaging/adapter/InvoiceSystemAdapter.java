package com.mycompany.entapp.snowman.infrastructure.messaging.adapter;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class InvoiceSystemAdapter {

    private final JmsTemplate jmsTemplate;

    public InvoiceSystemAdapter(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendInvoice(Serializable invoice) {
        jmsTemplate.convertAndSend("invoice.queue", invoice);
    }
}
