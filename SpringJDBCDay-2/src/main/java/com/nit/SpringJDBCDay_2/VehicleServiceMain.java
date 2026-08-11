package com.nit.SpringJDBCDay_2;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class VehicleServiceMain 
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext context = 
				new AnnotationConfigApplicationContext(AppConfig.class);

		VehicleServiceDao dao = context.getBean(VehicleServiceDao.class);

		VehicleService service = new 
				VehicleService(108, "Divya", "TG23891", "Bike Service", 20000.0);
		System.out.println();

		System.out.println("Data Inserted : " + dao.addService(service));
		VehicleService vs = dao.getServiceById(102);
		vs.vechicleDetails();
		System.out.println();

		List<VehicleService> list = dao.getAllService();

		list.forEach(System.out::println);
		System.out.println();

		service.setServiceType("Full Service");
		service.setServiceCost(5000);
		System.out.println();

		System.out.println("Updated : " + dao.updateService(service));
		System.out.println();

		System.out.println("Deleted : " + dao.deleteService(106));

	}

}
