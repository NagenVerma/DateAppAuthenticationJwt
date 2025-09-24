package com.example.Test.demo.Repo;

import com.example.Test.demo.Entity.Entity;
import org.springframework.data.mongodb.repository.MongoRepository;
@org.springframework.stereotype.Repository
public interface JRepository extends MongoRepository<Entity,String> {
}
