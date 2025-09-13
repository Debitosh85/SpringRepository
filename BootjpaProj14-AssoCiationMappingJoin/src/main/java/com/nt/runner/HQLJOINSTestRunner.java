package com.nt.runner;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import com.nt.service.IIplLeagueMgmtService;

public class HQLJOINSTestRunner implements CommandLineRunner
{
@Autowired
private IIplLeagueMgmtService service;

	@Override
	public void run(String... args) throws Exception {
		
		try {
			List<Object[]> list = service.fetchteamAndPlayersDataByJoins();
			list.forEach(row->{
				Arrays.toString(row);
			});
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	}
