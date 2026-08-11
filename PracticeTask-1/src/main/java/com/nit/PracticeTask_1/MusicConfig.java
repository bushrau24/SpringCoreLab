package com.nit.PracticeTask_1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.nit.PracticeTask_1")
public class MusicConfig 
{
	@Bean
	public Speaker speaker1()
	{
		return new Speaker();
	}
	
	@Bean
	public Speaker speaker2()
	{
		return new Speaker();
	}
	
	@Bean
	public Amplifier amplifier1()
	{
		return new Amplifier();	
	}
	@Bean
	public Amplifier amplifier2()
	{
		return new Amplifier();
		
	}

}
