package com.nt.main;

import java.util.Scanner;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.DiscountCalculator;

public class DependencyInjection {

	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationContext.xml");
		Object obj = ctx.getBean("discount");
		DiscountCalculator calc = (DiscountCalculator)obj;
		
		
		double finalPrice = calc.calculateDiscount();
		System.out.println("Discounted Price: " + finalPrice);

       
        ctx.close();
	}
}
