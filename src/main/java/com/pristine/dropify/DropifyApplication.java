package com.pristine.dropify;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class DropifyApplication {

	public static void main(String[] args) {
		SpringApplication.run(DropifyApplication.class, args);
	}

}
