package com.example.credit_application_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditDecisionEvent {

    private Long id;
    private boolean desicion;
}
