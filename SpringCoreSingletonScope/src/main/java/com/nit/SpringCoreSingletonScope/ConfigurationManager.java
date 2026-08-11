package com.nit.SpringCoreSingletonScope;

public class ConfigurationManager 
{
	private String applicationName;
	private String environment;
	
	public ConfigurationManager()
	{
		System.out.println("Default constructor for Configuration Manager class.");
	}
	
	public String getApplicationName()
	{
		return applicationName;
	}
	
	public void setApplicationName(String applicationName) 
	{
		this.applicationName = applicationName;
	}
	
	public String getEnvironment()
	{
		return environment;
	}
	
	public void setEnvironment(String environment) 
	{
		this.environment = environment;
	}

	@Override
	public String toString() 
	{
		return "ConfigurationManager [applicationName=" + applicationName + ", environment=" + environment + "]";
	}
	
	
	

}
