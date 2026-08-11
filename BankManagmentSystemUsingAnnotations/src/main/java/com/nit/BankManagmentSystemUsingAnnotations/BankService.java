package com.nit.BankManagmentSystemUsingAnnotations;

import org.springframework.stereotype.Component;

@Component
public class BankService 
{
	public BankService() 
	{
		System.out.println("Starting the bank server.");
		System.out.println("Verifying Security Certificates");
		System.out.println("Connecting to the Database.");
		System.out.println("Establishing Network Connection.");
		System.out.println ("Displaying Bank is Ready.");
		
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
