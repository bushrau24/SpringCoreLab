package com.nit.SpringCoreTaskDayUsingLomBokTask_2_18;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee 
{
	private int empId;
	private String empName;
	private double empSalary;
	private Department dept;

}
