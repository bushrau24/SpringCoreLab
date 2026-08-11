package com.nit.E_CommerceDiscountSystemTask_2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("forAllProduct")
@Scope("prototype")
@PropertySource(value = "com/nit/E_CommerceDiscountSystemTask_2/application.properties")
public class Product 
{
	@Value("${Product_Name}")
	private String productName;
	
	@Value("${Product_Id}")
	private String productId;
	
	@Value("${Product_Price}")
	private long productPrice;
	
	@Value("${Customer_isPremium}")
	private boolean customerIsPremium;
	
	public Product()
	{
		// TODO Auto-generated constructor stub
	}
	
	public double getFinalPrice()
	{
		if(customerIsPremium)
		{
			return productPrice - (productPrice * 20 / 100);
		}
		return productPrice;
		
	}
	
	public void productDetails()
	{
		System.out.println("----- PRODUCT DETAILS -----");
		System.out.println("Product Name is : "+productName);
		System.out.println("Product Id is : "+productId);
		System.out.println("Product Price is : "+productPrice);
		System.out.println("Customer Premium is : "+customerIsPremium);
	}

}
