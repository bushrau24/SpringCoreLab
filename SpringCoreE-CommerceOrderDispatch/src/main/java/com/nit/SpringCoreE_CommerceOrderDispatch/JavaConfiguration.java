package com.nit.SpringCoreE_CommerceOrderDispatch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.core.env.Environment;

@Configuration
@ComponentScan(basePackages = "com")
@PropertySources({
	@PropertySource(value="application.properties"),
	@PropertySource(value="domesticFedex.properties"),
	@PropertySource(value ="internationalFedex.properties")
})
public class JavaConfiguration
{
	
	
	@Autowired
	private Environment environment;

	@Bean
	public Bluedart bluedart()
	{
		Bluedart bluedart = new Bluedart();
		bluedart.setTrackingId(environment.getProperty("bluedartTracking"));
		return bluedart;
	}

	@Bean
	public Delhivery delhivery()
	{
		Delhivery delhivery = new Delhivery();
		delhivery.setTrackingId(environment.getProperty("delhiveryTracking"));
		return delhivery;
	}

	@Bean
	public DTDC dtdc()
	{
		DTDC dtdc = new DTDC();
		dtdc.setTrackingId(environment.getProperty("dtdcTracking"));
		return dtdc;
	}

	@Bean
	@Primary
	public Fedex fedexDomestic()
	{
		Fedex fedex = new Fedex();
		fedex.setVendorCode(environment.getProperty("domesticVendor"));
		fedex.setTrackingNumber(environment.getProperty("domesticTracking"));
		return fedex;
	}

	@Bean
	public Fedex fedexInternational()
	{
		Fedex fedex = new Fedex();
		fedex.setVendorCode(environment.getProperty("intlVendor"));
		fedex.setTrackingNumber(environment.getProperty("intlTracking"));
		return fedex;
	}

}
