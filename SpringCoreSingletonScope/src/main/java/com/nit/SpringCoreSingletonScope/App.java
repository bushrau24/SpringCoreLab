package com.nit.SpringCoreSingletonScope;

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
        
        ConfigurationManager c1 = context.getBean("ConfigurationManager", ConfigurationManager.class);
        
        ConfigurationManager c2 = context.getBean("ConfigurationManager", ConfigurationManager.class);
        
        System.out.println(c1);
        System.out.println(c2);
        System.out.println("Bothe Object Are Same ? " +(c1==c2));
        
        
        
    }
}
