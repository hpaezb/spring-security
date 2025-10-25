package com.hpaez.api.inventario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication /*(exclude = {DataSourceAutoConfiguration.class})*/

public class ApiBibliotecaV1Application {

	public static void main(String[] args) {
		SpringApplication.run(ApiBibliotecaV1Application.class, args);
	}


}