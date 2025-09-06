package indi.mongodb_with_spring_boot.repo;

import org.springframework.data.mongodb.repository.MongoRepository;


import indi.mongodb_with_spring_boot.model.Laptop;

public interface LaptopRepo extends MongoRepository<Laptop, String>{// primary key is String Id in mongo db

}
