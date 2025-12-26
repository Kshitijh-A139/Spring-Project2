package com.kodnest.sixthSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SixthSpringApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(SixthSpringApplication.class, args);
		Employee emp = ac.getBean(Employee.class);
		System.out.println(emp);
	}

}
