package com.nt;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.SeasonFinder;
@SpringBootApplication
public class Iocproj01DependencyinjectionApplication {
	@Bean
	public LocalDate createDate() {
		return LocalDate.now();
	}
	public static void main(String[] args) {
	ApplicationContext ctx =SpringApplication.run(Iocproj01DependencyinjectionApplication.class, args);
		
	SeasonFinder finder = ctx.getBean("Sf", SeasonFinder.class);
	
	String seasonName = finder.findseason();
	System.out.println("Season Name:"+seasonName);
	((ConfigurableApplicationContext)ctx).close();
	}

}
