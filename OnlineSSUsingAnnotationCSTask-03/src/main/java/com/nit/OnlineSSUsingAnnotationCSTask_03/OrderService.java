package com.nit.OnlineSSUsingAnnotationCSTask_03;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService
{
	@Autowired
	private PaymentService paymentService;
	
	public void placeOrder()
	{
		System.out.println("Order Placedd.");
		paymentService.makePayment();
		System.out.println("Thank u for Shopping..");
	}

}
