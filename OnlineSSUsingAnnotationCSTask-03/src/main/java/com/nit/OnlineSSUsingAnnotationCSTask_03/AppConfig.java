package com.nit.OnlineSSUsingAnnotationCSTask_03;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.nit.OnlineSSUsingAnnotationCSTask_03")
public class AppConfig 
{
	@Bean
	public PaymentService paymentService()
	{
		return new PaymentService();
		
	}

	@Bean
	public OrderService orderService()
	{
		return new OrderService();
		
	}
}
