package com.nt.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Repository.IplPlayerRepoSitory;
import com.nt.Repository.IplTeamRepoSitory;
import com.nt.entity.IplPlayer;
import com.nt.entity.IplTeam;

@Service
public class IIplServiceimpl implements IIplLeagueMgmtService {

    @Autowired
    private IplTeamRepoSitory teamRepo;

    @Autowired
    private IplPlayerRepoSitory playerRepo;

	@Override
	public List<Object[]> fetchteamAndPlayersDataByJoins() {
		
		return teamRepo.showteamAndPlayersdataUsingjoins();
	}

   
	}


