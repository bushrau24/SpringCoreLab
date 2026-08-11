package com.nit.SpringCoreSDICDIDay1;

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
       ApplicationContext context = new ClassPathXmlApplicationContext("application-context.xml");
       
       System.out.println("Using Setter Injuction");
       Book book1 = (Book) context.getBean("books");
       book1.displayBookDetails();
       
       System.out.println("-------------------------");
       System.out.println("Using Constructor Injuction");
       Book book2 = (Book) context.getBean("bookc");
       book2.displayBookDetails();
    }
}
