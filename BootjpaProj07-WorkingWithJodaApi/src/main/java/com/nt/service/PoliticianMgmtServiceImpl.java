package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Politician;
import com.nt.repository.PoliticianRepository;

@Service
public class PoliticianMgmtServiceImpl implements PoliticianMgmtService
{
	
 @Autowired
 PoliticianRepository PolRepo;
	

	@Override
	public String registerPolitician(Politician politician) {
		int idVal = PolRepo.save(politician).getPid();
		return "politician is registered with Party with the id value"+idVal;
	}

	public Politician showPoliticianById(int id) {
		return PolRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
	}

	@Override
	public Iterable<Politician> showAllPoliticians() {
		Iterable <Politician> it = PolRepo.findAll();
		return it;
	}

	
		
  

}
