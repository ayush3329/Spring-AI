package org.infy.basic01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Basic01Application implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(Basic01Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Server started");
	}


}
