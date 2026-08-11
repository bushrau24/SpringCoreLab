package com.nit.SpringCore;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class TrainingInstitute 
{
	private String instituteName;
	private List<String> branches;
	private Set<String> technologies;
	private Map<String, Integer>courseFees;
	
	
	
	public TrainingInstitute()
	{
		
	}
	
	
	public TrainingInstitute(String instituteName, List<String> branches, Set<String> technologies,
			Map<String, Integer> courseFees) 
	{
		super();
		this.instituteName = instituteName;
		this.branches = branches;
		this.technologies = technologies;
		this.courseFees = courseFees;
	}
	
	public String getInstituteName() 
	{
		return instituteName;
	}
	public void setInstituteName(String instituteName) {
		this.instituteName = instituteName;
	}
	public List<String> getBranches() {
		return branches;
	}
	public void setBranches(List<String> branches) {
		this.branches = branches;
	}
	public Set<String> getTechnologies() {
		return technologies;
	}
	public void setTechnologies(Set<String> technologies) {
		this.technologies = technologies;
	}
	public Map<String, Integer> getCourseFees() {
		return courseFees;
	}
	public void setCourseFees(Map<String, Integer> courseFees) {
		this.courseFees = courseFees;
	}


	@Override
	public String toString() {
		return "TrainingInstitute [instituteName=" + instituteName + ", branches=" + branches + ", technologies="
				+ technologies + ", courseFees=" + courseFees + "]";
	}
	
	
	

}
