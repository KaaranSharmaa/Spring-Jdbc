package com.Springjdbc.H2_db.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(DemoApplication.class, args);
		 
		student S =context.getBean(student.class);
		S.setMarks(10);
		S.setName("Karan");
		S.setId(90);

		Addstudents A = context.getBean(Addstudents.class);

	}
    
}
