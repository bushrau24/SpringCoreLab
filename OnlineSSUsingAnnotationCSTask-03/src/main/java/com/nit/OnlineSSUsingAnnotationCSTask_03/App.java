package com.nit.OnlineSSUsingAnnotationCSTask_03;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
       OrderService order = context.getBean(OrderService.class);
       order.placeOrder();
       
    }
}
