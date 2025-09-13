package com.nt.runner;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.IplPlayer;
import com.nt.entity.IplTeam;
import com.nt.service.IIplServiceimpl;

//@Component
public class OneToManyTestrunner implements CommandLineRunner
	{

		@Autowired
		private IIplServiceimpl service;

		@Override
		public void run(String... args) throws Exception {

			/*try {
				IplTeam team = new IplTeam("SRH","Kavayan","Cummins");
				IplPlayer player1 = new IplPlayer("Cummins","Australia",1000000.00);
				IplPlayer player2 = new IplPlayer("Klassen","SouthAfrica",11000000.00);
				
				//assignParent to child
				
				player1.setTeam(team);
				player2.setTeam(team);
				
				
				//assign childs to parent
				//team.setPlayers(Set.of(player,player2));
				
				Set<IplPlayer> childs = new HashSet<>();
				childs.add(player1);
				childs.add(player2);
				team.setPlayers(childs);
				
				//prepare List o having players
				
				List<IplPlayer> list = List.of(player1,player2);
				
				String msg = service.regiSterTeam(team);
				System.out.println(msg);
				
				String msg = service.registerIPLPlayer(list);
				System.out.println(msg);
				
			}catch(Exception e) {
				e.printStackTrace();
			}*/
			
			
			try {
				IplTeam team = new IplTeam("SRH","Kavayan","Cummins");
				IplPlayer player1 = new IplPlayer("Cummins","Australia",1000000.00);
				IplPlayer player2 = new IplPlayer("Klassen","SouthAfrica",11000000.00);
				
				//assignParent to child
				
				player1.setTeam(team);
				player2.setTeam(team);
				
				
				//assign childs to parent
				//team.setPlayers(Set.of(player,player2));
				
				Set<IplPlayer> childs = new HashSet<>();
				childs.add(player1);
				childs.add(player2);
				team.setPlayers(childs);
				
				
				//prepare List  having players
				//List<IplPlayer> list = List.of(player1,player2);
				
				/*String msg = service.regiSterTeam(team);
				System.out.println(msg);*/
				
				String msg = service.registerIPLPlayer(childs);
				System.out.println(msg);
				
			}catch(Exception e) {
				e.printStackTrace();
			}
		}

	}
