package com.nit.SpringCoreSingletoneScopeTask2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        
        ApplicationContext context=new ClassPathXmlApplicationContext("application-context.xml");
        
        AmbulanceService service1 = context.getBean("service", AmbulanceService.class);
        
        AmbulanceService service2 = context.getBean("service", AmbulanceService.class);
        
        System.out.println(service1);
        System.out.println(service2);
        
        System.out.println("Both Objects Are Same? " + (service1==service2));
        		
    }
}
