package com.mycompany.entapp.snowman.infrastructure.messaging.adapter;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class PayrollSystemAdapter {

    private final JmsTemplate jmsTemplate;

    public PayrollSystemAdapter(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendEmployeeData(Object employeeDTO) {
        jmsTemplate.convertAndSend("payroll.queue", employeeDTO);
    }
}
