package com.nit.SpringCoreCollectionAllType;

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
        
      Library library =  context.getBean("library", Library.class);
      
      System.out.println(library);
    }
}
