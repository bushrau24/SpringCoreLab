package com.nit.SpringCoreCollectionTypeUnique;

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
        StudentEnrollment student = context.getBean("course", StudentEnrollment.class);
        System.out.println(student);
    }
}
