package com.example.credit_application_service.datamodel;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CreditRepository extends CrudRepository<CreditEntity, Long> {

    Optional<CreditEntity> findById(Long id);

}
