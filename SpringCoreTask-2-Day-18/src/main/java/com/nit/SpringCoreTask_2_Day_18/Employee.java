package com.nit.SpringCoreTask_2_Day_18;

public class Employee
{
	private int employeeId;
	private String employeeName;
	private double employeeSalary;
	private Department dept;
	
	
	public Employee(int employeeId, String employeeName, double employeeSalary, Department dept) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.employeeSalary = employeeSalary;
		this.dept = dept;
	}


	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", employeeSalary="
				+ employeeSalary + ", dept=" + dept + "]";
	}
	
	
	

}
