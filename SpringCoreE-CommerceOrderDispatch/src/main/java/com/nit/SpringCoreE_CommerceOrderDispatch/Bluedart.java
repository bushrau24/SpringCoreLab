package com.nit.SpringCoreE_CommerceOrderDispatch;


public class Bluedart implements IShipment 
{
	private String trackingId;
	
	public Bluedart() {
		// TODO Auto-generated constructor stub
	}

	public void setTrackingId(String trackingId)
	{
		this.trackingId = trackingId;
	}



	@Override
	public boolean verifyShipment()
	{
		
		int index = trackingId.indexOf("#");
		if (index == -1)
		{
			return false;
		}

		String courierCode = trackingId.substring(0, index);
		String shippingNumber = trackingId.substring(index + 1);

		return courierCode.startsWith("BD") && shippingNumber.length() == 10;

	}
}
