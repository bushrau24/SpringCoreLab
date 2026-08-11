package com.nit.SpringCoreCollectionTypeUnique;

import java.util.Set;

public class StudentEnrollment 
{
	private Set<String> courseName;
	private Set<String> student;
	
	
	public StudentEnrollment(Set<String> courseName, Set<String> student) {
		super();
		this.courseName = courseName;
		this.student = student;
	}


	public Set<String> getCourseName()
	{
		return courseName;
	}


	public void setCourseName(Set<String> courseName) 
	{
		this.courseName = courseName;
	}


	public Set<String> getStudent() 
	{
		return student;
	}


	public void setStudent(Set<String> student) 
	{
		this.student = student;
	}


	@Override
	public String toString() {
		return "StudentEnrollment [courseName=" + courseName + ", student=" + student + "]";
	}
	
	public StudentEnrollment() {}
	
	

	

	
	

	
}
