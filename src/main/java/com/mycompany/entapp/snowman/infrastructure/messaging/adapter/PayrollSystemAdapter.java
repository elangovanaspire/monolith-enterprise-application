package com.mycompany.entapp.snowman.infrastructure.messaging.adapter;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessagePostProcessor;
import org.springframework.stereotype.Component;

import jakarta.jms.DeliveryMode;
import jakarta.jms.JMSException;
import jakarta.jms.Message;

import com.mycompany.entapp.snowman.application.dto.EmployeeDTO;

@Component
public class PayrollSystemAdapter {

    private final JmsTemplate jmsTemplate;

    public PayrollSystemAdapter(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendPayrollData(EmployeeDTO employeeDTO) {
        jmsTemplate.convertAndSend(employeeDTO, new MessagePostProcessor() {
            @Override
            public Message postProcessMessage(Message message) throws JMSException {
                message.setJMSDeliveryMode(DeliveryMode.PERSISTENT);
                return message;
            }
        });
    }
}
