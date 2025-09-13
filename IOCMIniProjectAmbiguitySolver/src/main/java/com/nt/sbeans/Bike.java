package com.nt.sbeans;

import org.springframework.stereotype.Component;

import com.nt.vehicle.Vehicle;

@Component("Bike")
public class Bike implements Vehicle {
	
	public void drive() {
		
		System.out.println("Bike is Moving In Style");
	}

}
