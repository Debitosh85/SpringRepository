package com.nt.sbean;

import java.time.LocalDate;

public class WishMesageGenearator {
	
	private LocalDate date;
	
	public void setDate(LocalDate date) {
		
		this.date = date;
	}
	public void Printdate() {
		System.out.println("Current date is:"+ date);
	}
	

}
