package com.hello.world.bootable_containers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class BootableContainersApplication {

	@GetMapping("/hello")
	public String helloWorld() {
		return "Hello! Welcome to Devoxx UK 2026";
	}

	public static void main(String[] args) {
		SpringApplication.run(BootableContainersApplication.class, args);
	}

}
