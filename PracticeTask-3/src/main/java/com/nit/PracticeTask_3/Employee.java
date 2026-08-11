package com.nit.PracticeTask_3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("classpath:com/nit/PracticeTask_3/employee.properties")
public class Employee
{
	@Value("${EmployeeName}")
	private String empName;
	
	@Value("${Department}")
	private String department;
	
	@Value("${EmployeeId}")
	private int empId;
	
	@Value("${EmployeeSalary}")
	private double empSalary;
	
	@Value("${Experience}")
	private int experience;
	
	
	public void employeeDetails()
	{
		System.out.println("----- Employee Details -----");
		System.out.println("Employee Name is : "+empName);
		System.out.println("Employee Department is : "+department);
		System.out.println("Employee Id is : "+empId);
		System.out.println("Employee Salary is : "+empSalary);
		System.out.println("Employee Experience is : "+experience);
	}

}
