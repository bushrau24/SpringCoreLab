package com.nit.SmartParkingManagementSystem;

import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("parking")
@Scope("prototype")
@PropertySource("com/nit/SmartParkingManagementSystem/application.properties")
@DependsOn("parkingInfrastructure")
public class Parking {
	private String vehicleNumber;
	private String ownerName;
	private int availableSlots;

	public Parking() {
		System.out.println("Parking Operation Ready..");
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public void setAvailableSlots(int availableSlots) {
		this.availableSlots = availableSlots;
	}

	public void vehicleEntry() {
		if (availableSlots > 0) {
			availableSlots--;
			System.out.println("Vechicle Enterd Successfully.");
			System.out.println("Available Slots : " + availableSlots);
		} else {
			System.out.println("Parking Full...!");
		}
	}

	public void vehicleExit() {
		availableSlots++;
		System.out.println("Vehicle Exited Successfully..");
		System.out.println("Available Slots : " + availableSlots);
	}

	public void showAvailableSlots() {
		System.out.println("Available Parking Slots : " + availableSlots);
	}

}
