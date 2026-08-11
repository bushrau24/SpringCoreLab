package com.nit.BankManagmentSystemUsingAnnotations;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("repo")
@Lazy
public class BankReportGeneration 
{
	public BankReportGeneration() 
	{
		
		System.out.println("All Format Updated.");
		System.out.println("All Formated Converted into database.");
		System.out.println("All the value is verified.");
		System.out.println("All the Environment is verified.");
	}
	
	public void reportGenerated()
	{
		System.out.println("All Customer Data is Stored.");
		
	}

}
