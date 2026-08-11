package com.nit.EmployeeSalaryPortalDay_1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("forAllEmployee")
@Scope("prototype")
@PropertySource(value="com/nit/EmployeeSalaryPortalDay_1/application.properties")
public class Employee {
	
	@Value("${Employee_name}")
	private String employeeName;
	
	@Value("${Employee_id}")
	private String employeeId;
	
	@Value("${Employee_experience}")
	private int employeeExperience;
	
	@Value("${Employee_basicSalary}")
	private long employeeBasicSalary;
	
	@Value("${Employee_projectCompleted}")
	private boolean employeeProjectCompleted;

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public long getIncrementSalary()
	{
		if(employeeProjectCompleted)
		{
			employeeBasicSalary = employeeBasicSalary + 50000;
		}
		
		return employeeBasicSalary;
		
	}
	
	public void showEmployeeDetails()
	{
		System.out.println("----- Employee Details -----");
		System.out.println("Employee Name is : "+employeeName);
		System.out.println("Employee Id is : "+employeeId);
		System.out.println("Employee Experience is : "+employeeExperience);
		System.out.println("Employee Salary is : "+employeeBasicSalary);
		System.out.println("Employee Project Completed : "+employeeProjectCompleted);
	}


}
