package com.nit.HospitalManagmentSystemUsingAnnotationDay2Task_1;

import org.springframework.stereotype.Component;

@Component
public class HospitalStartup
{
	public HospitalStartup() 
	{
		System.out.println("Starting The Hospital Server.");
		System.out.println("Verifying Doctor Credentials.");
		System.out.println("Connecting to the patient Database.");
		System.out.println("Establishing Netwokr Connection.");
		System.out.println("Hospital is Ready..");
		
		try
		{
			Thread.sleep(2000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	

}
