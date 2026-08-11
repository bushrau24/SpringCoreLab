package com.nit.StudentScholarshipManagmentSystemTask_4;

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
        ApplicationContext context=new ClassPathXmlApplicationContext("application-context.xml");
        
        Student std = context.getBean(Student.class);
        std.studentDetails();
        std.calculateRemainingFee();
        std.calculateScholarship();
    }
}
