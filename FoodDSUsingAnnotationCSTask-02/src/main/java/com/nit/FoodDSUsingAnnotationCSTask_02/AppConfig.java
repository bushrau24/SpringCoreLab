package com.nit.FoodDSUsingAnnotationCSTask_02;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.nit.FoodDSUsingAnnotationCSTask_02")
public class AppConfig 
{
	@Bean
	public Restaurant restaurant()
	{
		return new Restaurant();	
	}
	
	@Bean
	public DeliveryAgent deliveryAgent()
	{
		return new DeliveryAgent();
		
	}

}
