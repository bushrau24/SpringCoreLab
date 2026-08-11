package com.nit.SpringJDBCDay_2;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class VehicleServiceRowMapper implements RowMapper<VehicleService>
{

	@Override
	public VehicleService mapRow(ResultSet rs, int rowNum) throws SQLException 
	{
		
		VehicleService service=new VehicleService();
		service.setServiceId(rs.getInt(1));
		service.setOwnerName(rs.getString(2));
		service.setVehicleNumber(rs.getString(3));
		service.setServiceType(rs.getString(4));
		service.setServiceCost(rs.getDouble(5));	
		return service;
	}

}
