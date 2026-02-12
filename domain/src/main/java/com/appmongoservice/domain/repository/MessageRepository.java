package com.appmongoservice.domain.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.appmongoservice.domain.Message;

@Repository
public interface MessageRepository extends MongoRepository<Message, String> {

}
