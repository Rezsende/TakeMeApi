package com.pdv.api;

import com.pdv.api.model.PaymentMethod;
import com.pdv.api.repository.PaymentMethodRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class PdvApplication {

	public static void main(String[] args) {
		SpringApplication.run(PdvApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(PaymentMethodRepository paymentMethodRepository) {
		return (args) -> {

		};
	}
}
