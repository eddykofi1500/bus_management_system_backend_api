package com.khodersWorld.bus_management_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class BusManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(BusManagementSystemApplication.class, args);
	}
	@GetMapping("/hello")
	public String greetings(){
		return "Hello World";
	}

}
