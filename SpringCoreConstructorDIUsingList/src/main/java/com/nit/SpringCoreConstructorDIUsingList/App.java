package com.nit.SpringCoreConstructorDIUsingList;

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
        
        LunchCombo combo = context.getBean("lunchCombo", LunchCombo.class);
        
        System.out.println(combo);
    }
}
