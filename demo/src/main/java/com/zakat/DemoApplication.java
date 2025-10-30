package com.zakat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestControllerc
public class DemoApplication {

	public static void main(String[] args) {
        System.out.println("Hi welcome to java project");
        SpringApplication.run(DemoApplication.class, args);
	}
@GetMapping
    public String asalamuAliakum  (){
        return "Hello Asalamu alaikum";
    }
}
