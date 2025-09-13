package com.nt.service;

import com.nt.enitity.JobSeeker;

public interface IJobSeekerMgmtService
	{
		
		public String registerJobSeeker(JobSeeker seeker);
		public JobSeeker showjobSeekerByid(int id);

	}
