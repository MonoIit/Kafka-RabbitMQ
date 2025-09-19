package com.example.credit_application_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.BigInteger;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class CreditRequest {

    private BigDecimal amount;
    private BigDecimal duration;
    private BigDecimal income;
    private BigDecimal load;
    private BigDecimal rating;

}
