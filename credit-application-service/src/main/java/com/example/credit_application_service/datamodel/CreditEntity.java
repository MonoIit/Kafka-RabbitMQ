package com.example.credit_application_service.datamodel;

import com.example.credit_application_service.dto.CreditRequest;
import com.example.credit_application_service.model.RequestStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@Entity
public class CreditEntity {

    @Id
    @GeneratedValue
    private Long id;

    private BigDecimal amount;
    private BigDecimal duration;
    private BigDecimal income;
    private BigDecimal load;
    private BigDecimal rating;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    public CreditEntity(CreditRequest request) {
        this.amount = request.getAmount();
        this.duration = request.getDuration();
        this.income = request.getIncome();
        this.load = request.getLoad();
        this.rating = request.getRating();
        this.status = RequestStatus.PROCESSING;
    }

}
