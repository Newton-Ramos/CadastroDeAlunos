package com.escola.projeto.java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {



	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);

		//USAR LOG4J, INCLUIR DEPENDENCIA NO POM.XML

		//log.info("asdf");
		System.out.println("Sistema iniciado!");
		System.out.println("Projeto: Escola");


	}
}