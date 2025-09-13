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
    public String regiSterTeam(IplTeam team) {
        int idVal = teamRepo.save(team).getTid();
        return "Team Saved Having player with id value: " + idVal;
    }

    @Override
    public String registerIPLPlayer(Iterable<IplPlayer>list) {
        
        List<IplPlayer> savedList = playerRepo.saveAll(list);
        List<Integer> ids = savedList.stream()
                                     .map(IplPlayer::getPId)
                                     .collect(Collectors.toList());
        return ids.size()+"players saved with ids and their id values"+ids;
    }

	@Override
	public List<IplTeam> showAllTeamPlayers() {
		List<IplTeam>list = teamRepo.findAll();
		return list;
	}

	@Override
	public List<IplPlayer> showAllPlayersAndTeams() {
		List<IplPlayer> list = playerRepo.findAll();
		return list;
	}

	@Override
	public String deleteTeamitsPlayer(int tid) {
		
		IplTeam team = teamRepo.findById(tid).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		teamRepo.delete(team);
		return tid+"Team id and its players are deleted" ;
	}

	@Override
	public String deleteAllPlayersAndTheirTeam(int pid1, int pid2) {
		//load object
		List<IplPlayer>list = playerRepo.findAllById(List.of(pid1,pid2));
		//delete the child Object
		playerRepo.deleteAllInBatch(list);
		return list.size()+"players and their respective team is deleted";
	}

	@Override
	public String deleteAllPlayersOfTeam(int tid) {
		
		IplTeam team = teamRepo.findById(tid).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		//get All players of a team
		Set<IplPlayer> childs = team.getPlayers();
		//remove the link with parent from childs
		childs.forEach(ch->{
			ch.setTeam(null);
		});
		playerRepo.deleteAllInBatch(childs);
		return childs.size()+"no of players are deleted";
	}

	@Override
	public String deletePlayerFromATeam(int pid, int tid) {
		//Load IplPlayer Objects
		IplTeam team = teamRepo.findById(tid).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		
		IplPlayer player = playerRepo.findById(pid).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		
		//nullify Team from the Player
		player.setTeam(null);
		playerRepo.save(player);
		playerRepo.delete(player);
		return pid+"Player is Removed from"+tid+"Team" ;
	}

	@Override
	public String addNewPlayerToExistingTeam(IplPlayer player, int tid) {
		IplTeam team = teamRepo.findById(tid).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		//get all childs of the Parent Object
		Set<IplPlayer> players = team.getPlayers();
		//link new Player with team
		player.setTeam(team);
		players.add(player);
		//save /update the team
		teamRepo.save(team);
		return tid+"team added with new Player";
	}
}

