package com.nit.HospitalMSUsingAnnotationCSTask_01;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class MainClass 
{
    public static void main( String[] args )
    {
       ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
       
       Doctor doctor = context.getBean(Doctor.class);
       doctor.consult();
       
    }
}
