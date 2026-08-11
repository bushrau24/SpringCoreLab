package com.nit.SpringCoreTask_3_Day_18;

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
        
        Employee emp = context.getBean("employee", Employee.class);
        
        System.out.println(emp);
    }
}
