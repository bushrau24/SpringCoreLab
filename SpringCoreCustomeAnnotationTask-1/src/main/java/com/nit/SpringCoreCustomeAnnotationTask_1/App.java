package com.nit.SpringCoreCustomeAnnotationTask_1;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");

		Class<Employee> empData = Employee.class;

		EmployeeInfo annotationData = empData.getAnnotation(EmployeeInfo.class);

		//System.out.println("Data : " + annotationData);
		System.out.println("ID : " + annotationData.id());
		System.out.println("Name : " + annotationData.name());
		System.out.println("Department : " + annotationData.department());

	}
}
