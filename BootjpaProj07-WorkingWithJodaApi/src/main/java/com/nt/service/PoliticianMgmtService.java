package com.nt.service;

import com.nt.entity.Politician;

public interface PoliticianMgmtService
{
		
public String registerPolitician(Politician politician);

public Politician showPoliticianById(int id);
public Iterable<Politician> showAllPoliticians();
		
		
}
