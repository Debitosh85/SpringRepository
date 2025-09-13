package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import com.nt.entity.Politician;
import com.nt.service.PoliticianMgmtService;

public class DateandTimeRunner implements CommandLineRunner
	{
	
	@Autowired
	private PoliticianMgmtService polService;

	@Override
	public void run(String... args) throws Exception {
		
		try {
			
		polService.showAllPoliticians();
		
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}

	}
