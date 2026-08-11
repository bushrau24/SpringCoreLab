package com.nit.UsingAnnotationOnlineFDS;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class MainClass 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        
        FoodOrder food = context.getBean(FoodOrder.class);
     
       food.placeOrder();
    }
}
