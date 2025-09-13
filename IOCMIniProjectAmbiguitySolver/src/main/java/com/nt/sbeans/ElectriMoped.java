package com.nt.sbeans;

import org.springframework.stereotype.Component;

import com.nt.vehicle.Vehicle;

@Component("EMoped")
public class ElectriMoped implements Vehicle {
	
	public void drive() {
		System.out.println("Eletric Moped Moving in Style");
	}

}
