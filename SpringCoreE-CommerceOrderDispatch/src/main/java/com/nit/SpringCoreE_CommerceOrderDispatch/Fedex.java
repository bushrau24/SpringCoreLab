package com.nit.SpringCoreE_CommerceOrderDispatch;

import org.springframework.stereotype.Component;


public class Fedex implements IShipment
{
	private String vendorCode;
	private String trackingNumber;

	public Fedex() {
		// TODO Auto-generated constructor stub
	}

	public String getVendorCode() 
	{
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) 
	{
		this.vendorCode = vendorCode;
	}

	public String getTrackingNumber() 
	{
		return trackingNumber;
	}

	public void setTrackingNumber(String trackingNumber) 
	
	{
		this.trackingNumber = trackingNumber;
	}

	@Override
	public boolean verifyShipment()
	{
		 boolean validVendor =
		            vendorCode.equals("FEDEX-IN")
		            || vendorCode.equals("FEDEX-US");

		    return validVendor &&
		           trackingNumber.length() == 10;
	}

}
