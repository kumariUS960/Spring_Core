package com.tnsif.springcoreexample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class College {
private Student student;
	
	public College() { 
		System.out.println("College object created......");
	}
	
	public void setStudent(Student student) {
		this.student =student;
	}
	
	public void show() {
		System.out.println("Welcome to college");
		student.display();
	}

}
