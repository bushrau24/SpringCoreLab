package com.nit.SpringCoreCDIDay1;

public class Employee
{
	private int employeeId;
	private String employeeName;
	private double employeeSalary;
	public Employee(int employeeId, String employeeName, double employeeSalary) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.employeeSalary = employeeSalary;
	}
	
	
	
	public void displayEmpoyeeDetails()
	{
		System.out.println("Employee Id is : "+employeeId);
		System.out.println("Employee Name is :"+employeeName);
		System.out.println("Employee Salary is : "+employeeSalary);
	}

}
