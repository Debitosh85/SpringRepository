package com.nt.service;

import java.util.List;

import com.nt.entity.IplPlayer;
import com.nt.entity.IplTeam;

public interface IIplLeagueMgmtService
{
		
    public List<Object[]> fetchteamAndPlayersDataByJoins();
}
