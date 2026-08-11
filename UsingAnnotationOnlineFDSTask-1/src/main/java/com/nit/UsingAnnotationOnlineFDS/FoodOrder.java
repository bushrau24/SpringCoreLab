package com.nit.UsingAnnotationOnlineFDS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FoodOrder 
{
	
	private DeliveryService deliveryService;
	
	public FoodOrder(DeliveryService deliveryService) 
	{
	      this.deliveryService = deliveryService;
	}
	
	public void placeOrder()
	{
		System.out.println("Food Orderd Conformed.");
		deliveryService.delivery();
	}

}
