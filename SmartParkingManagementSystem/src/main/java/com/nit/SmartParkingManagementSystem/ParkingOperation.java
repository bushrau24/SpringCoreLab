package com.nit.SmartParkingManagementSystem;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ParkingOperation {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("com.nit.SmartParkingManagementSystem");
		Parking parking = context.getBean("parking", Parking.class);

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n===== SMART PARKING =====");
			System.out.println("1. Vehicle Entry");
			System.out.println("2. Vehicle Exit");
			System.out.println("3. Show Available Parking Slots");
			System.out.println("4. Generate Daily Parking Report");
			System.out.println("5. Exit");

			System.out.print("Enter Choice : ");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				parking.vehicleEntry();
				break;

			case 2:
				parking.vehicleExit();
				break;

			case 3:
				parking.showAvailableSlots();
				break;

			case 4:
				ParkingReportGeneration report = context.getBean(ParkingReportGeneration.class);

				report.generateReport();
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
