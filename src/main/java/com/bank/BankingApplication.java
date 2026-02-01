package com.bank;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "Banking Application",
				description = " Backend Rest API for Banking Application",
				version = "v1.0",
				contact = @Contact(
						name = "Krati Kayathwal",
						email = "kratikayathwal@gmail.com",
						url = "github-link"
				),
				license = @License(
						name = "ABC Bank",
						url = "github-link"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "Java Backend Application Documentation",
				url = "github-link"
		)

)
public class BankingApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankingApplication.class, args);
	}

}
