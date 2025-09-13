package com.nt;

import java.io.Closeable;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controller.EmployeeOperationsController;
import com.nt.model.Employee;

@SpringBootApplication
public class Iocproj02MiniprojectApplication {

	public static void main(String[] args) {
		
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter Desg1");
    String desg1 = sc.next().toUpperCase();
    System.out.println("Enter Desg2");
    String desg2 = sc.next().toUpperCase();
    System.out.println("Enter Desg3");
    String desg3 = sc.next().toUpperCase();
    
    System.out.println("User Inputs => " + desg1 + ", " + desg2 + ", " + desg3);

	//get IOC container
	ApplicationContext ctx =SpringApplication.run(Iocproj02MiniprojectApplication.class, args);
	//get Controller class obj ref
	EmployeeOperationsController controller = ctx.getBean("empController", EmployeeOperationsController.class);

	try {
		List<Employee> list = controller.processEmployessByDesg(desg1, desg2, desg3);
		list.forEach(emp->{
			System.out.println(emp);	
		});
		}
	catch(Exception e) {
		e.printStackTrace();
	}
	
	((ConfigurableApplicationContext) ctx).close();
	}

}
