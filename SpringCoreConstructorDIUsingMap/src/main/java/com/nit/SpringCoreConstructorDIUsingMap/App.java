package com.nit.SpringCoreConstructorDIUsingMap;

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
        
        DepartmentAllocation department =    context.getBean("departmentAllocation", DepartmentAllocation.class);
        
        System.out.println(department);
    }
}
