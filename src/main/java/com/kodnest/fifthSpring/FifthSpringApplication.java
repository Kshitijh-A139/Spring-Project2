package com.kodnest.fifthSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FifthSpringApplication {

	// FIELD INJECTION(FI)
	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(FifthSpringApplication.class, args);
		Employee emp = ac.getBean(Employee.class);
		System.out.println(emp);
	}

}
