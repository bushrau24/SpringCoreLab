package com.nit.HospitalManagmentSystemUsingAnnotationDay2Task_1;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class MedicalReportService {
	public MedicalReportService() {
		System.out.println("Preparing Medical Report...");
		System.out.println("Collecting Patient Records...");
		System.out.println("Verifying Report...");
	}

	public void generateReport() {
		System.out.println("Medical Report Generated Successfully.");
	}

}
