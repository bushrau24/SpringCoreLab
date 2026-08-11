package com.nit.UsingAnnotationHospitalAppointmentSystemTask_3;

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
       
       Appointment appointment = context.getBean(Appointment.class);
       
       appointment.bookAppointment();
    }
}
