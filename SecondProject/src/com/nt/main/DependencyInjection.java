package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.MessageGenerator;

public class DependencyInjection {

	public static void main(String[] args) {
	
		
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationContext.xml");
		Object obj = ctx.getBean("message");
		MessageGenerator generate = (MessageGenerator)obj;
		generate.genearteWishMessage();
		ctx.close();
	}

}
