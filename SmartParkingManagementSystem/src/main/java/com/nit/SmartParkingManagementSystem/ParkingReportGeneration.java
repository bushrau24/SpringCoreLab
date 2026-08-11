package com.nit.SmartParkingManagementSystem;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class ParkingReportGeneration {
	public ParkingReportGeneration() {
		System.out.println("Reading Parking Records...");
		System.out.println("Calculating Revenue...");
		System.out.println("Generating PDF Report...");
		System.out.println("Saving Report into Database...");
	}

	public void generateReport() {

		System.out.println("Daily Parking Report Generated Successfully.");
	}

}
