package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;

@Service
public class ILoginMgmtServiceimpl implements ILOginMgmtService
{

	@Autowired
	private EntityManager manager;
		
	@Override
	public String authneticate(String username, String password) {
		
		//create StoredProcedureQuery Object
		
		StoredProcedureQuery query = manager.createStoredProcedureQuery("p_authentication");
		query.registerStoredProcedureParameter(1, String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);
		query.registerStoredProcedureParameter(3, String.class, ParameterMode.OUT);
		
		//set Values of query params
		query.setParameter(1, username);
		query.setParameter(2, password);
		
		String result = (String)query.getOutputParameterValue(3);
		
		return result;
	}

	}
