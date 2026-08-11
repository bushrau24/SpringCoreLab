package com.nit.PracticeTask_2;

public class Employee 
{
	private String empName;
	private String department;
	private int empId;
	private double empSalary;
	private int experience;
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	
	
	public void employeeDetails()
	{
		System.out.println("----- Show Emplyee Details -----");
		System.out.println("Employee Name is : "+empName);
		System.out.println("Employee Department is : "+department);
		System.out.println("Employee Id is : "+empId);
		System.out.println("Employee Salary is : "+empSalary);
		System.out.println("Employee Experience is : "+experience);
	}

}
