package com.nit.SpringCoreLibraryManagmentScenario;

import java.util.List;

public class Library // This is Library Type Class
{
	private static int code = 100;
	
	private int libraryCode;
	private String libraryName;
	private String inChargePerson;
	private long contactNumber;
	private List<String> genres;

	
	
	public Library()
	{
		System.out.println("Object Has Been Created for Library.");
	}
	
	public Library(String libraryName)
	{
		System.out.println("Paremeterized Constructor for Library.");
		this.libraryName=libraryName;
	}
     
	public void init()
	{
		System.out.println("Init Method in Library Class.");
		this.libraryCode = code++;
	}
	
	public void destroy()
	{
		System.out.println("Destroy Method in Library Class.");
		this.libraryCode=0;
		this.libraryName=null;
		this.inChargePerson=null;
		this.contactNumber=0;
		this.genres=null;
	}

	public int getLibraryCode() 
	{
		return libraryCode;
	}

	public void setLibraryCode(int libraryCode) 
	{
		System.out.println("Setter for library code in Library Class.");
		this.libraryCode = libraryCode;
	}

	public String getLibraryName() 
	{
		return libraryName;
	}

	public void setLibraryName(String libraryName)
	{
		System.out.println("Setter for library Name in Library Class.");
		this.libraryName = libraryName;
	}

	public String getInChargePerson() 
	{
		return inChargePerson;
	}

	public void setInChargePerson(String inChargePerson)
	{
		System.out.println("Setter for Incharge Person in Library Class.");
		this.inChargePerson = inChargePerson;
	}

	public long getContactNumber()
	{
		return contactNumber;
	}

	public void setContactNumber(long contactNumber)
	{
		System.out.println("Setter for contact number in Library Class.");
		this.contactNumber = contactNumber;
	}

	public List<String> getGenres()
	{
		return genres;
	}

	public void setGenres(List<String> genres) 
	{
		System.out.println("Setter for genres in Library Class.");
		this.genres = genres;
	}

	@Override
	public String toString() 
	{
		return "Library [libraryCode=" + libraryCode + ", libraryName=" + libraryName + ", inChargePerson="
				+ inChargePerson + ", contactNumber=" + contactNumber + ", genres=" + genres + "]";
	}
	
	
	

}
