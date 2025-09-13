package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.service.VehicleService;

@SpringBootApplication
public class Iocproj02Miniproject1Application {

	public static void main(String[] args) {
		    ApplicationContext ctx =SpringApplication.run(Iocproj02Miniproject1Application.class, args);
		    
		    VehicleService serv = ctx.getBean("Vehicle",VehicleService.class);
		    serv.Journey();
		    
		    ((ConfigurableApplicationContext) ctx).close();
	}

}
