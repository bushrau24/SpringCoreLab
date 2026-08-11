package com.nit.UsingAnnotationMovieTickitBookingSystemTask_2;

import org.springframework.stereotype.Component;

@Component
public class MovieTicket 
{
	
	private PaymentGateway paymentGateway;
	
	public MovieTicket(PaymentGateway paymentGateway)
	{
		this.paymentGateway = paymentGateway;
	}
	
	public void bookTickit()
	{
		System.out.println("Movie Tickit Booked.");
		paymentGateway.makePayment();
	}

}
