package com.nit.SpringCoreLibraryManagmentScenario;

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
        
        LibraryService service = context.getBean("libraryService", LibraryService.class);
        
        System.out.println(service.getCodeAndName());
        System.out.println();
   
       
      Library library = context.getBean("library1", Library.class);
      int code = library.getLibraryCode();
      Library details=service.getDetails(code);
      if(details!=null)
      {
    	  System.out.println(details);
      }
      else
      {
    	  System.out.println("Library Not Found..");
      }
 
    }
}
