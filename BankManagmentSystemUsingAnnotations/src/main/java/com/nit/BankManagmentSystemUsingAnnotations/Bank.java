package com.nit.BankManagmentSystemUsingAnnotations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("forAllCustomer")
@Scope("prototype")
@PropertySource("com/nit/BankManagmentSystemUsingAnnotations/application.properties")
@DependsOn("bankService")
public class Bank 
{
	
	private String accountHolderName;
	private String accountNumber;
	private double balance;

	public Bank() 
	{
		System.out.println("Bank Operation All Set To Start..!");
	}
	
	@Value("${Bank_UserName}")
	public void setAccountHolderName(String accountHolderName)
	{
		this.accountHolderName = accountHolderName;
	}

	@Value("${Bank_accNumber}")
	public void setAccountNumber(String accountNumber)
	{
		this.accountNumber = accountNumber;
	}

	@Value("${Bank_currentBalance}")
	public void setBalance(double balance)
	{
		this.balance = balance;
	}


	public void deposit(double amount)
	{
		if(amount > 0)
		{
			balance = balance + amount;
			System.out.println("Amount Added Successfully..!! "+balance);
		}
		else
		{
			System.out.println("Enter Valid Amount.");
		}
			
	}
	
	public void withdraw(double amount)
	{
		if(balance >= amount && amount > 0)
		{
			balance -= amount;
			System.out.println("Amount Withdraw Successfully.."+balance);
		}
		else
		{
			System.out.println("Invalid Amount.");
		}
	}
	
	public void showBalance()
	{
		System.out.println("Current Balance is : "+balance);
	}

	public void showBankDetails() 
	{
		System.out.println("----- BANK DETAILS -----");
		System.out.println("Account Holder Name : " + accountHolderName);
		System.out.println("Account NUmber : " + accountNumber);
		System.out.println("Current Balance : " + balance);
	}

}
