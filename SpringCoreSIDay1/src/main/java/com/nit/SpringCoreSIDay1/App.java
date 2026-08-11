package com.nit.SpringCoreSIDay1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context = new ClassPathXmlApplicationContext("application-context.xml");
       
       Student std = (Student) context.getBean("student");
       std.displayStudentInformation();
       
    
    }
}
