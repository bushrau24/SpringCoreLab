package com.nit.SpringCoreSingletoneScopeTask2;

public class AmbulanceService 
{
	private String serviceName;
	private long contactNumber;
	private String city;
	
	public AmbulanceService()
	{
		System.out.println("Default Constructor for Ambulane Service Class.");
	}

	
	
	
	public AmbulanceService(String serviceName, long contactNumber, String city) {
		super();
		this.serviceName = serviceName;
		this.contactNumber = contactNumber;
		this.city = city;
	}




	@Override
	public String toString() 
	{
		return "AmbulanceService [serviceName=" + serviceName + ", contactNumber=" + contactNumber + ", city=" + city
				+ "]";
	}
	
	

}
