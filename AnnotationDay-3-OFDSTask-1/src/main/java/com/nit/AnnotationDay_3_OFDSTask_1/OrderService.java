package com.nit.AnnotationDay_3_OFDSTask_1;


public class OrderService
{
	private int orderId;
	private RestaurantService restaurantService;
	private Customer customer;
	
	public OrderService(int orderId, RestaurantService restaurantService, Customer customer) {
		super();
		this.orderId = orderId;
		this.restaurantService = restaurantService;
		this.customer = customer;
	}



	public void placeOrder()
	{
		System.out.println("Order Placed Successfully...");
		System.out.println();
	}

}
