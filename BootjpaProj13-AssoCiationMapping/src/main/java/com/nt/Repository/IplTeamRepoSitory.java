package com.nt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.IplTeam;

public interface IplTeamRepoSitory extends JpaRepository<IplTeam, Integer>
{

}
