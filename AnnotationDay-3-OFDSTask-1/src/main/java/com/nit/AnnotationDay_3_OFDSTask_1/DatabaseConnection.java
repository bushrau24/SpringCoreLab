package com.nit.AnnotationDay_3_OFDSTask_1;

public class DatabaseConnection 
{
	private String variableName;
	
	public DatabaseConnection(String variableName) 
	{
		super();
		this.variableName = variableName;
	
	}

	public void connectDatabase()
	{
		System.out.println("Database Connected Successfully.");
		System.out.println();
	}

}
