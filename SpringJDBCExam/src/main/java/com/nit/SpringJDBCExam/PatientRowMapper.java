package com.nit.SpringJDBCExam;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class PatientRowMapper implements RowMapper<Patient> {

	@Override
	public Patient mapRow(ResultSet rs, int rowNum) throws SQLException {
		Patient patient = new Patient();
		patient.setPatientId(rs.getInt("patient_id"));
		patient.setPatientName(rs.getString("patient_name"));
		patient.setAge(rs.getInt("age"));
		patient.setGender(rs.getString("gender"));
		patient.setDisease(rs.getString("disease"));
		patient.setDoctorName(rs.getString("doctor_name"));
		patient.setContactNUmber(rs.getLong("contact_number"));

		return patient;
	}

}
