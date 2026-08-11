package com.nit.PracticeTask_5;

import org.springframework.stereotype.Component;

@Component
public class Employee 
{
	private String empName;
	private String department;
	private int empId;
	private double empSalary;
	private int experience;
	
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}


	public String getEmpName() {
		return empName;
	}


	public void setEmpName(String empName) {
		this.empName = empName;
	}


	public String getDepartment() {
		return department;
	}


	public void setDepartment(String department) {
		this.department = department;
	}


	public int getEmpId() {
		return empId;
	}


	public void setEmpId(int empId) {
		this.empId = empId;
	}


	public double getEmpSalary() {
		return empSalary;
	}


	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}


	public int getExperience() {
		return experience;
	}


	public void setExperience(int experience) {
		this.experience = experience;
	}
	
	 public void employeeDetails() {
	        System.out.println("Employee Name : " + empName);
	        System.out.println("Department : " + department);
	        System.out.println("Employee Id : " + empId);
	        System.out.println("Employee Salary : " + empSalary);
	        System.out.println("Experience : " + experience);
	    }

}
