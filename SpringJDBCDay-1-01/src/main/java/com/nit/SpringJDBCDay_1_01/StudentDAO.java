package com.nit.SpringJDBCDay_1_01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDAO
{
	private static final String SQL_QUERY_FOR_COUNT = "SELECT COUNT(*) FROM Student";

	private static final String SQL_QUERY_FOR_NAME = "SELECT STUDENTNAME FROM Student WHERE STUDENTID=?";
	
	private static final String SQL_QUERY_FOR_FEE = "select Fees from Student where STUDENTID = ?";

	//private static final String SQL_QUERY_FOR_ALL = "select * from Student";

	@Autowired
	private JdbcTemplate template;

	public StudentDAO(JdbcTemplate template) 
	{
		super();
		this.template = template;
	}

	public Integer getStudentCount() 
	{
		return template.queryForObject(SQL_QUERY_FOR_COUNT, Integer.class);

	}

	public String getStudentName(int studentId) 
	{
		return template.queryForObject(SQL_QUERY_FOR_NAME, String.class, studentId);
	}

	public Double getStudentFees(int studentId) 
	{
		return template.queryForObject(SQL_QUERY_FOR_FEE, Double.class, studentId);
	}
	
	

}
