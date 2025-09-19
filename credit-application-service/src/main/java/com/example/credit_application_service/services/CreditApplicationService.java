package com.example.credit_application_service.services;

import com.example.credit_application_service.datamodel.CreditEntity;
import com.example.credit_application_service.datamodel.CreditRepository;
import com.example.credit_application_service.dto.CreditRequest;
import com.example.credit_application_service.dto.CreditResponse;
import com.example.credit_application_service.event.CreditDecisionEvent;
import com.example.credit_application_service.event.CreditEvent;
import com.example.credit_application_service.model.RequestStatus;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CreditApplicationService {
    private final CreditRepository repository;
    private final KafkaTemplate<String, CreditEvent> kafkaTemplate;

    @Value("${kafka.topic.name}")
    private String KAFKA_TOPIC;

    public RequestStatus getRequest(Long id) {
        return repository.findById(id)
                .map(CreditEntity::getStatus)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Long addRequest(CreditRequest creditRequest) {
        CreditEntity entity = new CreditEntity(creditRequest);
        entity = repository.save(entity);

        CreditEvent event = new CreditEvent(entity);

        kafkaTemplate.send(KAFKA_TOPIC, event);
        return entity.getId();
    }

    @RabbitListener(queues = "credit-decisions")
    public void handleCreditDecision(CreditDecisionEvent event) {
        System.out.println(event);
        repository.findById(event.getId())
                .ifPresent(entity -> {
                    entity.setStatus(event.isApproved() ?
                            RequestStatus.APPROVED : RequestStatus.REJECTED);
                    repository.save(entity);
                });
    }

}
