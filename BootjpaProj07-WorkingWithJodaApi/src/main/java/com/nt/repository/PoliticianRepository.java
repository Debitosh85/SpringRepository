package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Politician;

public interface PoliticianRepository extends JpaRepository<Politician, Integer>
	{

	}
