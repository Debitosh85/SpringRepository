package com.nt.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nt.entity.IplTeam;

public interface IplTeamRepoSitory extends JpaRepository<IplTeam, Integer>
{

		//@Query("select t.tid,t.tname,t.owner,t.captain,p.pid,p.pname,p.paddress,p.price from IplTeam t innerjoin t.players p ")
		//@Query("select t.tid,t.tname,t.owner,t.captain,p.pid,p.pname,p.paddress,p.price from IplTeam t leftjoin t.players p ")
		 @Query("select t.tid,t.tname,t.owner,t.captain,p.pid,p.pname,p.paddress,p.price from IplTeam t  rightjoin t.players p ")
		 public List<Object[]> showteamAndPlayersdataUsingjoins();
}
