package com.example.credit_application_service.event;

import com.example.credit_application_service.datamodel.CreditEntity;
import com.example.credit_application_service.model.RequestStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditEvent {

    private Long id;
    private RequestStatus status;
    private BigDecimal amount;
    private BigDecimal duration;
    private BigDecimal income;
    private BigDecimal load;
    private BigDecimal rating;

    public CreditEvent(CreditEntity entity) {
        this.id = entity.getId();
        this.status = entity.getStatus();
        this.amount = entity.getAmount();
        this.duration = entity.getDuration();
        this.income = entity.getIncome();
        this.load = entity.getLoad();
        this.rating = entity.getRating();
    }
}
