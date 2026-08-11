package com.nit.SpringCoreTask_2_Day_18;

public class Department 
{
	private int deptId;
	private String deptName;
	private String deptLocation;
	
	
	public Department() {
		// TODO Auto-generated constructor stub
	}


	public Department(int deptId, String deptName, String deptLocation) {
		super();
		this.deptId = deptId;
		this.deptName = deptName;
		this.deptLocation = deptLocation;
	}


	@Override
	public String toString() {
		return "Department [deptId=" + deptId + ", deptName=" + deptName + ", deptLocation=" + deptLocation + "]";
	}
	
	

}
