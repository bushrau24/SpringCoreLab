package com.nit.StudentScholarshipManagmentSystemTask_4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component()
@Scope("prototype")
@PropertySource(value = "com/nit/StudentScholarshipManagmentSystemTask_4/application.properties")
public class Student {
	@Value("${Student_name}")
	private String studentName;

	@Value("${Student_id}")
	private String studentId;

	@Value("${Student_percentage}")
	private int studentPercentage;

	@Value("${Student_fee}")
	private long studentFee;

	@Value("${Student_isEligible}")
	private boolean studentIsEligible;

	private long scholarship;

	public Student() {
		// TODO Auto-generated constructor stub
	}

	public long calculateScholarship() {

		if (studentPercentage >= 75 && studentIsEligible) {
			scholarship = 25000;
		} else {
			scholarship = 0;
		}

		return scholarship;
	}

	public long calculateRemainingFee() {

		return studentFee - calculateScholarship();
	}

	public void studentDetails() {
		System.out.println("----- Student Scholarship Details");
		System.out.println("Student Name : " + studentName);
		System.out.println("Student Id " + studentId);
		System.out.println("Student Percentage is : " + studentPercentage);
		System.out.println("Student Fee : " + studentFee);
		System.out.println("Student Eligibility : " + studentIsEligible);
		System.out.println("Scholarship : " + calculateScholarship());
		System.out.println("Remaning Fee : " + calculateRemainingFee());
	}

}
