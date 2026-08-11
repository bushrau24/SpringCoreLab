package com.nit.AnnotationDay_3_OFDSTask_1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan("com.nit.AnnotationDay_3_OFDSTask_1")
public class AppConfig 
{
	@Bean
	public DatabaseConnection databaseConnection()
	{
		DatabaseConnection data = new DatabaseConnection("MySql");
		data.connectDatabase();
		return data;
		
		
	}
	
	@Bean
	public PaymentGateway paymentGateway()
	{
		PaymentGateway payment = new PaymentGateway("PhonePay");
		payment.startGateway();
		return payment;
	}
	
	@Bean
	public RestaurantService restaurantService()
	{
		RestaurantService service = new RestaurantService("Maharashtra Darbar");
		service.initializeRestaurant();
		return service;
	}
	
	@Bean
	public Customer customer()
	{
		Customer customer = new Customer(1, "Bushra UNtwale");
		customer.showCustomer();
		return customer;
	}
	
	@Bean
	public OrderService orderService()
	{
		OrderService order = new OrderService(1001, restaurantService(), customer());
		return order;
	}
	

}
