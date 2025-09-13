package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Repository.IjobSeekerRepository;
import com.nt.enitity.JobSeeker;

@Service
public class JobSeekerMgmtServiceImpl implements IJobSeekerMgmtService
	{
		@Autowired
		private IjobSeekerRepository jsRepo;

	@Override
	public String registerJobSeeker(JobSeeker seeker) {
		
		int idVal = jsRepo.save(seeker).getJsid();
		
		return "jonSeeker is registered with"+idVal;
	}

	@Override
	public JobSeeker showjobSeekerByid(int id) {
		return jsRepo.findById(id).orElseThrow(()->new IllegalArgumentException("invalid"));
	}

	}
