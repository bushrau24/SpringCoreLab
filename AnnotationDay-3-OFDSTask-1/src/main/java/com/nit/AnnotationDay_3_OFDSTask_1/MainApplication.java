package com.nit.AnnotationDay_3_OFDSTask_1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApplication 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new 
        		AnnotationConfigApplicationContext(AppConfig.class);
 

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        Customer c1 = context.getBean(Customer.class);
        c1.showCustomer();

        Customer c2 = context.getBean(Customer.class);
        c2.showCustomer();

        System.out.println();
        System.out.println("Customer Object 1 :");
        System.out.println(c1);

        System.out.println();
        System.out.println("Customer Object 2 :");
        System.out.println(c2);
        
        
        
        
        
        
        
        
        
    }
}
