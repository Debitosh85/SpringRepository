package com.nt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.enitity.JobSeeker;

public interface IjobSeekerRepository extends JpaRepository<JobSeeker, Integer>
{

}
