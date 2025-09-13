package com.nt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.IplPlayer;

public interface IplPlayerRepoSitory extends JpaRepository<IplPlayer, Integer>
{

}
