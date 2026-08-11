package com.nit.SpringJDBCDay_2;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class VehicleServiceDaoImpl implements VehicleServiceDao {
	private static final String SQL_QUERY_FOR_INSERT = "INSERT INTO vehicle_service VALUES(?,?,?,?,?)";

	private static final String SQL_QUERY_FOR_GETID = "select * from vehicle_service where service_id = ?";

	private static final String SQL_QUERY_FOR_SELECT_ALL = "SELECT * FROM vehicle_service";

	private static final String SQL_QUERY_FOR_UPDATE = "UPDATE vehicle_service SET owner_name=?,vehicle_number=?,"
			+ "service_type=?,service_cost=? WHERE service_id=?";

	private static final String SQL_QUERY_forDELETE = "DELETE FROM vehicle_service WHERE service_id=?";

	
	private JdbcTemplate templete;
	@Autowired
	public VehicleServiceDaoImpl(JdbcTemplate templete) {
		super();
		this.templete = templete;
	}

	@Override
	public int addService(VehicleService service) {
		return templete.update(SQL_QUERY_FOR_INSERT, 
				service.getServiceId(),
				service.getOwnerName(),
				service.getVehicleNumber(),
				service.getServiceType(),
				service.getServiceCost());
	}

	@Override
	public VehicleService getServiceById(int serviceId) {
		return templete.queryForObject(SQL_QUERY_FOR_GETID, 
				new VehicleServiceRowMapper(), serviceId);
	}

	@Override
	public List<VehicleService> getAllService() {

		return templete.query(SQL_QUERY_FOR_SELECT_ALL, new VehicleServiceRowMapper());
	}

	@Override
	public int updateService(VehicleService service) {

		return templete.update(SQL_QUERY_FOR_UPDATE,
				service.getOwnerName(), 
				service.getVehicleNumber(),
				service.getServiceType(),
				service.getServiceCost(), 
				service.getServiceId());
	}

	@Override
	public int deleteService(int serviceId) {
		return templete.update(SQL_QUERY_forDELETE, serviceId);
	}

}
