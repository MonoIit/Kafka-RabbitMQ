package com.example.credit_application_service.controllers;

import com.example.credit_application_service.dto.CreditRequest;
import com.example.credit_application_service.dto.CreditResponse;
import com.example.credit_application_service.model.RequestStatus;
import com.example.credit_application_service.services.CreditApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/credit-application/")
@RequiredArgsConstructor
public class CreditController {
    private final CreditApplicationService serviceHuevice;

    @GetMapping("request/{id}")
    public RequestStatus getRequest(
            @PathVariable(name = "id") Long id
    ) {
        return serviceHuevice.getRequest(id);
    }

    @PostMapping("request")
    public CreditResponse postRequest(
            @RequestBody CreditRequest creditRequest
    ) {
        System.out.println(creditRequest);
        Long id = serviceHuevice.addRequest(creditRequest);
        return new CreditResponse(id);
    }
}
