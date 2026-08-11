package com.nit.SmartParkingManagementSystem;

import org.springframework.stereotype.Component;

@Component
public class ParkingInfrastructure {
	public ParkingInfrastructure() {
		System.out.println("Activate Parking Gate Sensors");
		System.out.println("Initialize CCTV Cameras");
		System.out.println("Connect Payment Gateway");
		System.out.println("Start Vehicle Detection System");
		System.out.println("Parking System Ready");

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

}
