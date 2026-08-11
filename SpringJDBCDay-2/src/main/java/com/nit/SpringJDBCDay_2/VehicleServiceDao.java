package com.nit.SpringJDBCDay_2;

import java.util.List;

public interface VehicleServiceDao
{
	int addService(VehicleService service);

	VehicleService getServiceById(int serviceId);

	List<VehicleService> getAllService();

	int updateService(VehicleService service);

	int deleteService(int serviceId);

}
