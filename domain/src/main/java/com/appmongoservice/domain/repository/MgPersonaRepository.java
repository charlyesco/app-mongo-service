package com.appmongoservice.domain.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.appmongoservice.domain.MgPersona;

@Repository
public interface MgPersonaRepository extends MongoRepository<MgPersona, String> {

}
