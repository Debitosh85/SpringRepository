package com.nt.runner;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.IplPlayer;
import com.nt.entity.IplTeam;
import com.nt.service.IIplLeagueMgmtService;

//]@Component
public class OneToManyTestRunner1 implements CommandLineRunner {

    @Autowired
    private IIplLeagueMgmtService service;

    @Override
    public void run(String... args) throws Exception {
		/*try {
		List<IplTeam> list = service.showAllTeamPlayers();
		list.forEach(team -> {
		    System.out.println("Team (Parent): " + team);
		
		    Set<IplPlayer> players = team.getPlayers();
		    players.forEach(player -> {
		        System.out.println("   Player (Child): " + player);
		    });
		});
		} catch (Exception e) {
		e.printStackTrace();
		}*/
    	
    	
    	try {
    		List<IplPlayer> list = service.showAllPlayersAndTeams();
    		list.forEach(player->{
    		System.out.println("child:"+player);
    		System.out.println("Parent::");
    		IplTeam team = player.getTeam();
    		System.out.println("Team:"+team);
    		System.out.println("-------------------");
    		});
    		}
    	     catch(Exception e) {
    		  e.printStackTrace();
    		}
    		
    	}
    }

