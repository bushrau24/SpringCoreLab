package com.nit.HospitalManagmentSystemUsingAnnotationDay2Task_1;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new 
        		AnnotationConfigApplicationContext
        		("com.nit.HospitalManagmentSystemUsingAnnotationDay2Task_1");
        
        Patient patient = context.getBean("allPatient", Patient.class);
        
        Scanner sc = new Scanner(System.in);

        while(true)
        {
            System.out.println("\n===== Hospital Management =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Book Appointment");
            System.out.println("4. Generate Medical Report");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch(choice)
            {
            case 1:
                patient.regsisterPatient();
                break;

            case 2:
                patient.searchPatient();
                break;

            case 3:
                patient.bookAppointment();
                break;

            case 4:
                MedicalReportService report =
                        context.getBean(MedicalReportService.class);

                report.generateReport();
                patient.showPatientDetails();
                break;

            case 5:
                System.out.println("Thank You...");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}
