package com.nt.model;

import lombok.Data;

@Data //Gives setters ,getters,toString(),hasCode(),equals() etc...
public class Employee {
	private Integer eno;
	private String ename;
	private String desg;
	private Float salary;
	private Float grossSalary;
	private Float netSalary;
}
