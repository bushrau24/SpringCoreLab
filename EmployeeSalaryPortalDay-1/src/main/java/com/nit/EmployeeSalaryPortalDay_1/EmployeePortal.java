package com.nit.EmployeeSalaryPortalDay_1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeePortal {

	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("application-context.xml");
		
		Employee emp = context.getBean("forAllEmployee",Employee.class);
		emp.showEmployeeDetails();
		System.out.println(emp.getIncrementSalary());
		
	}
}
