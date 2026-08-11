package com.nit.SpringCoreTask_3_Day_18;

public class Department 
{
	private String deptName;
	private int deptId;
	private String deptLocation;
	
	public Department() {
		// TODO Auto-generated constructor stub
	}
	
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public String getDeptLocation() {
		return deptLocation;
	}
	public void setDeptLocation(String deptLocation) {
		this.deptLocation = deptLocation;
	}

	@Override
	public String toString() {
		return "Department [deptName=" + deptName + ", deptId=" + deptId + ", deptLocation=" + deptLocation + "]";
	}
	
	

}
