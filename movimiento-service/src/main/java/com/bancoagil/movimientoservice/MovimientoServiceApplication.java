package com.bancoagil.movimientoservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class MovimientoServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MovimientoServiceApplication.class, args);
	}

}
