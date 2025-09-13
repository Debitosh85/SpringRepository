package com.nt.DAO;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nt.model.Employee;

public interface IEmployeeMagmtDAO {
	
	public List<Employee> showEmployeeByDesg(String desg1,String desg2,String degs3)throws Exception;
	
}
