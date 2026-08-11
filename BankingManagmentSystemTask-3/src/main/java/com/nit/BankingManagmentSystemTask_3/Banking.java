package com.nit.BankingManagmentSystemTask_3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("bank")
@Scope("prototype")
@PropertySource(value = "com/nit/BankingManagmentSystemTask_3/application-properties")
public class Banking {
	
	@Value("${Account_holderName}")
	private String accountHolderName;
	
	@Value("${Account_number}")
	private long accountNumber;
	
	@Value("${Current_balance}")
	private long currentBalance;
	
	@Value("${Withdraw_amount}")
	private long withdrawAmount;
	
	@Value("${Deposit_amount}")
	private long depositAmount;
	
	private long updatedBalance;

	public Banking() {
		// TODO Auto-generated constructor stub
	}

	public long withdraw() {
		if (currentBalance > withdrawAmount) {
			updatedBalance = currentBalance - withdrawAmount;
		} else {
			System.out.println("Insufficient Balance.");
			updatedBalance = currentBalance;
		}
		return currentBalance;

	}

	public long deposit() {

		updatedBalance = withdraw() + depositAmount;
		return updatedBalance;
	}

	public void showBankDetails() {
		System.out.println("----- BANK DETAILS -----");
		System.out.println("Account Holder Name : " + accountHolderName);
		System.out.println("Account Number : " + accountNumber);
		System.out.println("Current Balance : " + currentBalance);
		System.out.println("Withdraw Amount : " + withdrawAmount);
		System.out.println("Deposit Amount : " + depositAmount);
		System.out.println("Final Balance is :"+deposit());
	}

}
