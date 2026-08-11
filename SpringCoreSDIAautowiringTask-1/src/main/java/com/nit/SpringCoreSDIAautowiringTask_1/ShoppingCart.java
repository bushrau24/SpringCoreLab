package com.nit.SpringCoreSDIAautowiringTask_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ShoppingCart 
{
	private PaymentService paymentService;

	@Autowired
	public void setPaymentService(PaymentService paymentService) 
	{
		this.paymentService = paymentService;
	}
	
	public void checkOut()
	{
		System.out.println("Shopping cart CheckOtt..");
		paymentService.pay();
	}

}
