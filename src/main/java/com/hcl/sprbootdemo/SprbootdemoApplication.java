package com.hcl.sprbootdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class SprbootdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SprbootdemoApplication.class, args);
		System.out.println("Spring Boot App Started Sucessfully....");
	}

}
