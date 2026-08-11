package com.nit.HospitalMSUsingAnnotationCSTask_01;

import org.springframework.stereotype.Component;

@Component
public class Patient
{
	private String name;
	private String disease;
	
	
	public Patient() 
	{
		// TODO Auto-generated constructor stub
	}
	
	
	public Patient(String name, String disease) {
		super();
		this.name = name;
		this.disease = disease;
	}
	
	public void getPatientDetails()
	{
		
		System.out.println("Patient Name is : "+name);
		System.out.println("Disease : "+disease);
	}
	
	
	

}
