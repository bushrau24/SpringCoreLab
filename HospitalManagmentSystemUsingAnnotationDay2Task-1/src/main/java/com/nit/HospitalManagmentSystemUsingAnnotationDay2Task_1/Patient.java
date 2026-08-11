package com.nit.HospitalManagmentSystemUsingAnnotationDay2Task_1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("allPatient")
@Scope("prototype")
@DependsOn("hospitalStartup")
@PropertySource("com/nit/HospitalManagmentSystemUsingAnnotationDay2Task_1/application.properties")
public class Patient 
{
	
	private String patientName;
	private String doctorName;
	private String disease;
	private int patientAge;
	
	public Patient() 
	{
		System.out.println("Patient Service is Ready..");
	}

	@Value("${Patient_Name}")
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	@Value("${Doctor_Name}")
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	@Value("${Disease}")
	public void setDisease(String disease) {
		this.disease = disease;
	}
	@Value("${Patient_Age}")
	public void setPatientAge(int patientAge) {
		this.patientAge = patientAge;
	}
	
	public void regsisterPatient()
	{
		System.out.println("Patient Regsistered Successfully.");
	}
	
	public void searchPatient()
	{
		System.out.println("Patient Found.");
	}
	
	public void bookAppointment()
	{
		System.out.println("Appointment Booked With Dr. "+doctorName);
	}

	public void showPatientDetails()
	{
		System.out.println("----- PATIENT DETAILS -----");
		System.out.println("Patient Name : "+patientName);
		System.out.println("Doctor Name : "+doctorName);
		System.out.println("Daisecs : "+disease);
		System.out.println("Patient Age : "+patientAge);
	}
	
	
	
	

}
