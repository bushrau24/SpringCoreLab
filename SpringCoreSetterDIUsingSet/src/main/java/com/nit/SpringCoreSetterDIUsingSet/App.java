package com.nit.SpringCoreSetterDIUsingSet;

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
        
        TrainingInstitute training = context.getBean("trainingInstitute", TrainingInstitute.class);
        
        System.out.println(training);
    }
}
