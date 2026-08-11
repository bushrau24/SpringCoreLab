package com.nit.AnnotationDay_3_OFDSTask_1;

import org.springframework.context.annotation.Scope;

@Scope("prototype")
public class Customer
{
	private int customerId;
	private String customerName;
	
	public Customer(int customerId, String customerName) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
	}

	public void setCustomerId(int customerId) 
	{
		this.customerId = customerId;
	}

	public void setCustomerName(String customerName) 
	{
		this.customerName = customerName;
	}

	public void showCustomer()
	{
		System.out.println("Customer is Created");
		System.out.println("Customer Id : "+customerId);
		System.out.println("Customer Name : "+customerName);
		System.out.println();
	}

}
