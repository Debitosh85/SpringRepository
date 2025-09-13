package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.nt.vehicle.Vehicle;

@Component("Vehicle")
public class VehicleService {
	
	@Autowired
	@Qualifier("EMoped")
	private Vehicle vehicle;
	
	public void Journey() {
		vehicle.drive();
	}

}
