package com.example.Test.demo.controller;

import com.example.Test.demo.Entity.Entity;
import com.example.Test.demo.Service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/journal")
public class RestController {

    @Autowired
    private Service service;

    //get
    @GetMapping
    public List<Entity> getAll() {
        return service.getAll();
    }
    //post
    @PostMapping
    public boolean post(@RequestBody Entity entity) {
        service.put(entity);
        return true;
    }
    //getbyid
    @GetMapping("/id/{myId}")
    public Entity get(@PathVariable String myId) {
        return service.getById(myId).orElse(null);
    }
    //delete
    @DeleteMapping("/id/{myId}")
    public void delete(@PathVariable String myId){
        service.deleteById(myId);
    }

    @DeleteMapping("/all")
    public void deleteAll() {
        service.deleteAll();
    }
    //put
    @PutMapping("/id/{myId}")
    public void put(@PathVariable String myId,@RequestBody Entity entity) {
        Entity entity1 = service.getById(myId).orElse(null);
        if(entity1 != null) {
            entity1.setTitle(entity.getTitle()!=null && !entity.getTitle().equals("")?entity.getTitle():entity1.getTitle());
            entity1.setContent(entity.getContent()!=null && !entity.getContent().equals("")?entity.getContent():entity1.getContent());
        }
        service.put(entity1);
    }

}
