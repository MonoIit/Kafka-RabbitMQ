package com.example.credit_processing_service.services;

import com.example.credit_application_service.event.CreditDecisionEvent;
import com.example.credit_application_service.event.CreditEvent;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class CreditProcessingService {
    private final RabbitTemplate rabbitTemplate;


    @KafkaListener(topics = "credit-application", groupId = "credit-processing-service")
    public void processCredit(CreditEvent event) {
        System.out.println(event);
        BigDecimal monthlyPayment = calculateMonthlyPayment(event.getAmount(), event.getDuration());
        BigDecimal totalMonthlyPayments = monthlyPayment.add(event.getLoad());
        boolean approved = totalMonthlyPayments.compareTo(event.getIncome().multiply(BigDecimal.valueOf(0.5))) <= 0;

        CreditDecisionEvent decision = new CreditDecisionEvent(event.getId(), approved);
        rabbitTemplate.convertAndSend("credit-decisions", decision);
    }

    private BigDecimal calculateMonthlyPayment(BigDecimal amount, BigDecimal duration) {
        return amount.divide(duration, 2, RoundingMode.HALF_UP);
    }

}
