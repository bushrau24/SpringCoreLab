package com.nit.PracticeTask_4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("classpath:com/nit/PracticeTask_4/employee.properties")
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
	        System.out.println("Employee Name : " + empName);
	        System.out.println("Department : " + department);
	        System.out.println("Employee Id : " + empId);
	        System.out.println("Employee Salary : " + empSalary);
	        System.out.println("Employee Experience : " + experience);
	    }

}
