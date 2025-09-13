package com.nt.sbeans;

import org.springframework.stereotype.Component;

import com.nt.vehicle.Vehicle;

@Component("Car")
public class Car implements Vehicle {
	
	public void drive() {
		System.out.println("Car is Moving in Style");
	}

}
