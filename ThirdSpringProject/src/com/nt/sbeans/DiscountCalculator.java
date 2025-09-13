package com.nt.sbeans;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class DiscountCalculator {

	
	private LocalDate currentDate;
	private double price;
	
	public void setCurrentDate(LocalDate currentDate) {
		this.currentDate = currentDate;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public double getPrice() {
		return price;
	}
	public double calculateDiscount( ) {
		
	   DayOfWeek week1 = LocalDate.now().getDayOfWeek();
	   double discountPrice;
		
		if(week1==DayOfWeek.SATURDAY|| (week1==DayOfWeek.SUNDAY)) {
			
			discountPrice= price - (price*0.20);
			System.out.println("Weekend - 20% Discount Applied");
		}
		else {
			discountPrice = price - (price*0.10);
			System.out.println("Weekday - 10% Discount Applied");
		}
		return discountPrice;
		
	}
}
