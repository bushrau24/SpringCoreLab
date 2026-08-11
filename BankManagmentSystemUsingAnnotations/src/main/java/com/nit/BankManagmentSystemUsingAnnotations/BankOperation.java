package com.nit.BankManagmentSystemUsingAnnotations;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BankOperation
{
	public static void main(String[] args) 
	{
		ApplicationContext context = new AnnotationConfigApplicationContext(
				"com.nit.BankManagmentSystemUsingAnnotations");
		Bank bank = context.getBean("forAllCustomer", Bank.class);

		Scanner sc = new Scanner(System.in);

		while(true) 
		{
			System.out.println("Enter ur Choice");
			System.out.println("Press 1 for Deposit.");
			System.out.println("Press 2 for Withdraw.");
			System.out.println("Press 3 for Check Balance.");
			System.out.println("Press 4 for Generating Report.");
			System.out.println("Press 5 for Exit.");

			int choice = sc.nextInt();
			switch (choice)
			{
			
			case 1:
				System.out.println("Enter Amount For Deposit.");
				double depositAmount = sc.nextDouble(); 
				bank.deposit(depositAmount);
				break;
				
			case 2:
				System.out.println("Enter The Amount For Withdraw.");
				double withdrawAmount = sc.nextDouble();
				bank.withdraw(withdrawAmount);
				break;
				
			case 3:
				bank.showBalance();
				break;
				
			case 4:
				BankReportGeneration bank2 = context.getBean(BankReportGeneration.class);
				bank2.reportGenerated();
			    bank.showBankDetails();
				break;
			
			default:
				System.out.println("Thank u for Visiting..!!");
				System.exit(0);
			}
		}

	}
}
