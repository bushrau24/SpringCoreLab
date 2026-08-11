package com.nit.SpringCoreE_CommerceOrderDispatch;


public class Delhivery implements IShipment
{
	private String trackingId; // "DLKA#123456789012"

	public Delhivery()
	{
		
	}

	public void setTrackingId(String trackingId) {
		this.trackingId = trackingId;
	}
	
	public boolean verifyShipment() 
	{
		
		int index = trackingId.indexOf("#");
		if (index == -1)
		{
			return false;
		}

		String courierCode = trackingId.substring(0, 2);
		String stateCode = trackingId.substring(2, index);
		String shipmentNumber = trackingId.substring(index + 1);

		return courierCode.equals("DL") && stateCode.length() == 2 && shipmentNumber.length() == 12;
	}

}
