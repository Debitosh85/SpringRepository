package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.IntrestCalculator;

public class DependencyInjection {

	public static void main(String[] args) {
		
		
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationContext.xml");
		Object obj = ctx.getBean("Intrest");
		IntrestCalculator calc = (IntrestCalculator)obj;
		double sI = calc.intrestCalc();
		
		System.out.println("Simple Intrest of Provided value is:"+sI);
		
		
		ctx.close();

	}

}
