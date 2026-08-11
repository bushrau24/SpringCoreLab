package com.nit.SpringCoreCollectionType;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nit.food_delivery.FoodCard;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext( "application-context.xml");
        FoodCard fc = context.getBean("food",FoodCard.class);
        System.out.println(fc);
    }
}
