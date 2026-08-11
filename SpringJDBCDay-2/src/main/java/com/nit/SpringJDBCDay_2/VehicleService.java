package com.nit.SpringJDBCDay_2;

public class VehicleService 
{
	private int serviceId;
	private String ownerName;
	private String vehicleNumber;
	private String serviceType;
	private double serviceCost;
	
	public VehicleService()
	{
		// TODO Auto-generated constructor stub
	}

	public VehicleService(int serviceId, String ownerName, String vehicleNumber, String serviceType,
			double serviceCost) {
		super();
		this.serviceId = serviceId;
		this.ownerName = ownerName;
		this.vehicleNumber = vehicleNumber;
		this.serviceType = serviceType;
		this.serviceCost = serviceCost;
	}

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public double getServiceCost() {
		return serviceCost;
	}

	public void setServiceCost(double serviceCost) {
		this.serviceCost = serviceCost;
	}
	
//	 @Override
//	public String toString() {
//		return "VehicleService [serviceId=" + serviceId + ", ownerName=" + ownerName + ", vehicleNumber="
//				+ vehicleNumber + ", serviceType=" + serviceType + ", serviceCost=" + serviceCost + "]";
//	}

	 public void vechicleDetails()
	 {
		 System.out.println("Service ID : "+serviceId);
		 System.out.println("Owner Name : "+ownerName);
		 System.out.println("Vehicle Number : "+vehicleNumber);
		 System.out.println("Service Type : "+serviceType);
		 System.out.println("Service Cost : "+serviceCost);
	 }

}
