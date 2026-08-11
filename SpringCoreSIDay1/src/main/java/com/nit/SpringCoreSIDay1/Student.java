package com.nit.SpringCoreSIDay1;

public class Student 
{
	private int rollNumber;
	private String studentName;
	private String course;
	
	public int getRollNumber() {
		return rollNumber;
	}
	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	
	public void displayStudentInformation()
	{
		System.out.println("Student Roll Number is :"+rollNumber);
		System.out.println("Student Name is :" +studentName);
		System.out.println("Student Course is : "+course);
	}
	
	

}
