package com.example.credit_application_service.datamodel;

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CreditRepository extends CrudRepository<CreditEntity, Long> {

    Optional<CreditEntity> findById(Long id);

}
