package com.nit.SpringJDBCExam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PatientDAO {
	private JdbcTemplate template;

	private static final String SQL_QUERY_FOR_INSERT = 
			"insert into patient values (?,?,?,?,?,?,?)";

	private static final String SQL_QUERY_FOR_ALLPATIENTS = 
			"select * from patient";

	private static final String SQL_QUERY_FOR_PATIENT = 
			"select * from patient where patient_id = ?";

	private static final String SQL_QUERY_FOR_UPDATE = 
			"update patient set "
			+ "patient_name=?, age=?, gender=?, disease=?, " 
					+ "doctor_name=?, contact_number=? "
			+ "WHERE patient_id=?";

	private static final String SQL_QUERY_FOR_DELETE = 
			"delete from patient where patient_id = ?";

	@Autowired
	public PatientDAO(JdbcTemplate template) {
		super();
		this.template = template;
	}

	public int addPatient(Patient patient) {
		return template.update(SQL_QUERY_FOR_INSERT,
				patient.getPatientId(), 
				patient.getPatientName(),
				patient.getAge(),
				patient.getGender(),
				patient.getDisease(),
				patient.getDoctorName(), 
				patient.getContactNUmber());
	}

	public List<Patient> getAllPatients()
	{
		return template.query(SQL_QUERY_FOR_ALLPATIENTS,
				new PatientRowMapper());

	}

	public Patient getPatientById(int patientId)
	{
		return template.queryForObject(SQL_QUERY_FOR_PATIENT, 
				new PatientRowMapper(), 
				patientId);

	}

	public int updatePatient(Patient patient)
	{
		return template.update(SQL_QUERY_FOR_UPDATE,
				patient.getPatientName(), 
				patient.getAge(),
				patient.getGender(),
				patient.getDisease(),
				patient.getDoctorName(), 
				patient.getContactNUmber(), 
				patient.getPatientId());
	}

	public int deletePatient(int patientId)
	{
		return template.update(SQL_QUERY_FOR_DELETE, patientId);
	}

}
