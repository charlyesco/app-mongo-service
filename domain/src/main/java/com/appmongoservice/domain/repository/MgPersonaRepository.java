package com.appmongoservice.domain.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.appmongoservice.domain.MgPersona;

@Repository
public interface MgPersonaRepository extends MongoRepository<MgPersona, String> {

    @Query("{ 'id_persona' : ?0 }")
    MgPersona findByIdPersona(Long idPersona);

}
