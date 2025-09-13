package com.nt.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.service.ILOginMgmtService;
@Component
public class AuthenticationTestRunner implements CommandLineRunner
	{
		@Autowired
		private ILOginMgmtService service;
	@Override
	public void run(String... args) throws Exception {
		
		String result = service.authneticate("Sibu","begum");
		
		System.out.println(result);
		
		
	}

	}
