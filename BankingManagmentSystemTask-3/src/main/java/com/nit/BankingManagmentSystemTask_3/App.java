package com.nit.BankingManagmentSystemTask_3;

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
        
        Banking bank = context.getBean("bank", Banking.class);
        bank.showBankDetails();
        System.out.println(bank.deposit());
        System.out.println(bank.withdraw());
    }
}
