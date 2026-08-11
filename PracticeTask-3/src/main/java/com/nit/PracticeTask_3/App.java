package com.nit.PracticeTask_3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context=new ClassPathXmlApplicationContext("application-context.xml");
       
       Employee emp=context.getBean(Employee.class);
       emp.employeeDetails();
    }
}
