package com.nit.AnnotationDay_3_OFDSTask_1;

import org.springframework.context.annotation.DependsOn;

@DependsOn("paymentGateway")

public class RestaurantService
{
	private String restaurantName;
	
	public RestaurantService(String restaurantName) 
	{
		super();
		this.restaurantName = restaurantName;
		
	}
	

	public void initializeRestaurant()
	{
		System.out.println("Restaurant Service Initialized...");
		System.out.println();
	}

}
