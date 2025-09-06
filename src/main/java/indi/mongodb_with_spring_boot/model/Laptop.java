package indi.mongodb_with_spring_boot.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data

@Document
public class Laptop {
@Id
private String id;// Mongo db store id as string
private int price;
private String color;
private String make;
}
