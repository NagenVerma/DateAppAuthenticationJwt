package com.example.Test.demo.Service;

import com.example.Test.demo.Entity.Entity;
import com.example.Test.demo.Repo.JRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;
@org.springframework.stereotype.Service
public class Service {
    @Autowired
    private JRepository repository;

    //get
    public List<Entity> getAll() {
        return repository.findAll();
    }

    //put
    public boolean put(Entity entity) {
        repository.save(entity);
        return true;
    }
    //getbyid
    public Optional<Entity> getById(String id) {
        return repository.findById(id);
    }
    //delete
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    //deleteAll
    public void deleteAll() {
        repository.deleteAll();
    }








}
