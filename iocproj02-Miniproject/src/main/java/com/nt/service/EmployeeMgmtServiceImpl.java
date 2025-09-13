package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.DAO.IEmployeeMagmtDAO;
import com.nt.model.Employee;

@Service("empService")
public class EmployeeMgmtServiceImpl implements IEmployeemgmtService {

	@Autowired
	private IEmployeeMagmtDAO empDAO;
	
	@Override
	public List<Employee> fetchEmployeesBydesg(String desg1, String desg2, String desg3) throws Exception {
		
		desg1 = desg1.toUpperCase();
		desg2 = desg2.toUpperCase();
		desg3 = desg3.toUpperCase();
		
		List<Employee> list = empDAO.showEmployeeByDesg(desg1, desg2, desg3);
		
		//calculate grossSalary & netSalary of Employee
		
		list.forEach(emp->{;
		emp.setGrossSalary(emp.getSalary()+ (emp.getSalary()*0.5f));
		emp.setNetSalary(emp.getGrossSalary()-(emp.getGrossSalary()*0.2f));
		});
		
		return list;
	}

}
