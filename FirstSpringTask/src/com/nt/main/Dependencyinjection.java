package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbean.WishMesageGenearator;

public class Dependencyinjection {
	public static void main(String[] args) {
		
		
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationcontext.xml");
		Object obj = ctx.getBean("Wish");
		WishMesageGenearator generate = (WishMesageGenearator)obj;
		generate.Printdate();
		
		
		
	}

}
