package com.nit.SpringCoreE_CommerceOrderDispatch;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ShipmentApp 
{
    public static void main( String[] args )
    {
    	
        ApplicationContext context=new AnnotationConfigApplicationContext(JavaConfiguration.class);
        OrderDispatch order= context.getBean(OrderDispatch.class);
        order.dispatchOrder();
    }
}
