package com.example.Test.demo.Entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Setter
@Getter
public class Entity {
    private String id;
    private String title;
    private String content;
}
