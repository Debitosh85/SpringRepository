package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import com.nt.entity.IplPlayer;
import com.nt.service.IIplLeagueMgmtService;

public class OneToManyAssiciationTestRunner2 implements CommandLineRunner
	{
		@Autowired
		private IIplLeagueMgmtService service;

	@Override
	public void run(String... args) throws Exception {
		
		/*try{
			
			//cascade Operation is  not only for nonSelect it also for non Select also
			
			String msg = service.deleteTeamitsPlayer(101);
			System.out.println(msg);
		}
		catch(Exception e) {
			e.printStackTrace();
		}*/
		
		/*try {
			String msg = service.deleteAllPlayersAndTheirTeam(101, 102);
			System.out.println(msg);
		}
		catch(Exception e) {
			e.printStackTrace();
		}*/
		
		/*try {
			String msg = service.deleteAllPlayersOfTeam(2);
			System.out.println(msg);
		}catch(Exception e) {
			e.printStackTrace();
		}*/
		
		
		/*try {
			String msg = service.deletePlayerFromATeam(2, 2);
			System.out.println(msg);
		}catch(Exception e) {
			e.printStackTrace();
		}*/
		
		try {
			IplPlayer player = new IplPlayer("surya","mumbai",5698667.0);
			String msg = service.addNewPlayerToExistingTeam(player, 2);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	}
