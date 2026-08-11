package com.nit.SpringCoreSDIAautowiringTask_1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context = new ClassPathXmlApplicationContext("application-context.xml");
        
        ShoppingCart cart=context.getBean(ShoppingCart.class);
        cart.checkOut();
    }
}
