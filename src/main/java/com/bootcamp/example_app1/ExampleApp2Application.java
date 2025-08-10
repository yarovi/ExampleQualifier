package com.bootcamp.example_app1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ExampleApp2Application {

	@Autowired
	@Qualifier("cafeService")
	BebidaService bebidaService;
	public static void main(String[] args) {

		ConfigurableApplicationContext ctx = SpringApplication.run (ExampleApp2Application.class);
		System.out.println("Hola, BootCamp de Spring boot");

		ExampleApp2Application app = ctx.getBean(ExampleApp2Application.class);
		app.ejecutarServicio();

	}

	public  void ejecutarServicio(){
		bebidaService.preparar();
	}

}
