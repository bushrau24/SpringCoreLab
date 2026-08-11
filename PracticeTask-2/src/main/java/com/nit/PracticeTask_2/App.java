package com.nit.PracticeTask_2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("application-context.xml");
        Employee emp = context.getBean("emp", Employee.class);
        emp.employeeDetails();
    }
}
