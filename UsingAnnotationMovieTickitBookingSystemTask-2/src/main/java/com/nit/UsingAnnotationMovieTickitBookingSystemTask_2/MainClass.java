package com.nit.UsingAnnotationMovieTickitBookingSystemTask_2;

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
        
        MovieTicket tickit = context.getBean(MovieTicket.class);
        tickit.bookTickit();
        
        
    }
}
