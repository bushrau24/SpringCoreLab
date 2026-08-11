package com.nit.food_delivery;

import java.util.ArrayList;

public class FoodCard 
{
	private ArrayList<String> dish;
	
	public FoodCard() 
	{
		// TODO Auto-generated constructor stub
	}

	public FoodCard(ArrayList<String> dish)
	{
		super();
		this.dish = dish;
	}

	public ArrayList<String> getDish()
	{
		return dish;
	}

	public void setDish(ArrayList<String> dish)
	{
		this.dish = dish;
	}

	@Override
	public String toString() 
	{
		return "FoodCard [dish=" + dish + "]";
	}
	
	

}
