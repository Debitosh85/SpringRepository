package com.nt.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nt.model.Employee;

@Repository
public class EmployeeDAOimpl implements IEmployeeMagmtDAO {
	
	public static final String GET_EMPS_BY_DESG =
	    "SELECT EMPID, ENAME, JOB, SALARY FROM EMP WHERE UPPER(JOB) IN (UPPER(?), UPPER(?), UPPER(?)) ORDER BY JOB";

	@Autowired
	private DataSource ds;

	@Override
	public List<Employee> showEmployeeByDesg(String desg1, String desg2, String desg3) throws Exception {
	    System.out.println("DataSource object classname::" + ds.getClass());

	    // ✅ Print the designations passed to the query
	    System.out.println("Query Inputs => " + desg1 + ", " + desg2 + ", " + desg3);

	    List<Employee> list = new ArrayList<>();

	    try (Connection con = ds.getConnection();
	         PreparedStatement ps = con.prepareStatement(GET_EMPS_BY_DESG)) {

	        ps.setString(1, desg1);
	        ps.setString(2, desg2);
	        ps.setString(3, desg3);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Employee emp = new Employee();
	                emp.setEno(rs.getInt(1));
	                emp.setEname(rs.getString(2));
	                emp.setDesg(rs.getString(3));
	                emp.setSalary(rs.getFloat(4));
	                list.add(emp);
	            }
	        }

	    } catch (SQLException se) {
	        throw se;
	    } catch (Exception e) {
	        throw e;
	    }

	    return list;
	}
}
