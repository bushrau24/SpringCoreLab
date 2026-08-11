package com.nit.SpringCoreTaskDay_18;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Employee 
{
	private int employeeId;
	private String employeeName;
	private double employeeSalary;
	private Department department;
	
	

}
