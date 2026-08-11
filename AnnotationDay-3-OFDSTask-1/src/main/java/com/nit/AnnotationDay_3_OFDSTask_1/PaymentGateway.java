package com.nit.AnnotationDay_3_OFDSTask_1;

import org.springframework.context.annotation.DependsOn;

@DependsOn("databaseConnection")
public class PaymentGateway 
{
	private String gatewayName;
	
	public PaymentGateway(String gatewayName)
	{
		super();
		this.gatewayName = gatewayName;
		
	}


	public void startGateway()
	{
		System.out.println("Payment Gateway Successfully. ");
		System.out.println();
	}

}
