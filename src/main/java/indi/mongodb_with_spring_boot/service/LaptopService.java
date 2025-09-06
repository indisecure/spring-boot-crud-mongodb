package indi.mongodb_with_spring_boot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import indi.mongodb_with_spring_boot.model.Laptop;
import indi.mongodb_with_spring_boot.repo.LaptopRepo;

@Service
public class LaptopService {
@Autowired
private LaptopRepo  repo;

public Laptop save(Laptop laptop) {
	return repo.save(laptop);
}

public List<Laptop> findAll() {
	return repo.findAll();
}

public Laptop findById(String id) {
	return repo.findById(id).orElse(null);
}

public void deleteById(String id) {
	repo.deleteById(id);
}
}
