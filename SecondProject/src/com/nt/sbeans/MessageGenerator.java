package com.nt.sbeans;

import java.time.LocalTime;

public class MessageGenerator {
	
	private LocalTime currentDateTime;

	public void setCurrentDateTime(LocalTime currentDateTime) {
		this.currentDateTime = currentDateTime;
	}
	public void genearteWishMessage() {
		
		int hour = currentDateTime.getHour();
		if(hour < 12) {
			System.out.println("Good Morning");
		}
		else if(hour < 18) {
			System.out.println("Good Afternoon");
		}
		else {
			System.out.println("Good Evening");
		}
	}
	
	

}
