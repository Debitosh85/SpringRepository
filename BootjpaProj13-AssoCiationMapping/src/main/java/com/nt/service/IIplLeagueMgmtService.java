package com.nt.service;

import java.util.List;

import com.nt.entity.IplPlayer;
import com.nt.entity.IplTeam;

public interface IIplLeagueMgmtService
{
		public String regiSterTeam (IplTeam team);
		public String registerIPLPlayer(Iterable<IplPlayer>list);
		public List<IplTeam>showAllTeamPlayers();
		public List<IplPlayer>showAllPlayersAndTeams();
		public String deleteTeamitsPlayer(int id);
		public String deleteAllPlayersAndTheirTeam(int pid1,int pid2);
		public String deleteAllPlayersOfTeam(int tid);
		public String deletePlayerFromATeam(int pid,int tid);
		public String addNewPlayerToExistingTeam(IplPlayer player,int tid);
		

}
