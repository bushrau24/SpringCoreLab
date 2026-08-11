package com.nit.HospitalMSUsingAnnotationCSTask_01;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.nit.HospitalMSUsingAnnotationCSTask_01")
public class AppConfig 
{
	@Bean
	public Patient patient()
	{
		return new Patient("Bushra", "Fever");
	}
	
	@Bean
	public Doctor doctor()
	{
		return new Doctor();
	}

}
