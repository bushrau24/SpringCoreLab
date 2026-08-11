package com.nit.FoodDSUsingAnnotationCSTask_02;

import org.springframework.stereotype.Component;

@Component
public class Restaurant 
{
	public void prepareFood()
	{
		System.out.println("Restaurant prepared Veg Biryani.");
	}

}
