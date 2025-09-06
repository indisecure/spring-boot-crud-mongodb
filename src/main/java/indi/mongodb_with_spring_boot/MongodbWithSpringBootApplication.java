package indi.mongodb_with_spring_boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@EnableScheduling
@SpringBootApplication
public class MongodbWithSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(MongodbWithSpringBootApplication.class, args);
	}

}
