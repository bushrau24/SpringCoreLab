package com.nit.UsingAnnotationHospitalAppointmentSystemTask_3;

import org.springframework.stereotype.Component;

@Component
public class Appointment 
{
	private DoctorService doctorService;
	
	public Appointment(DoctorService doctorService)
	{
		this.doctorService = doctorService;
	}
	
	public void bookAppointment()
	{
		System.out.println("Appoitment Booked Successfully.");
		doctorService.consult();
	}

}
