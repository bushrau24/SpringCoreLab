package com.nit.SpringJDBCDay_1_01;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        
        StudentDAO dao=context.getBean(StudentDAO.class);
        
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Number of Students : "+dao.getStudentCount());
        System.out.println("Enter Student ID : ");
         int studentId=sc.nextInt();
        System.out.println("Student Name : "+dao.getStudentName(studentId));
        System.out.println("Fee : "+dao.getStudentFees(studentId));
     
    }
}
