package com.appmongoservice.domain.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.appmongoservice.domain.Test;

@Repository
public interface TestRepository extends MongoRepository<Test, String> {

}
