package com.nit.SpringCoreCollectionKeyValue;

import java.util.Map;

public class RechargePlan 
{
	private Map<String, Integer> plan;
	
	public RechargePlan()
	{
		
	}

	public RechargePlan(Map<String, Integer> plan) {
		super();
		this.plan = plan;
	}

	public Map<String, Integer> getPlan() {
		return plan;
	}

	public void setPlan(Map<String, Integer> plan) {
		this.plan = plan;
	}

	@Override
	public String toString() {
		return "RechargePlan [plan=" + plan + "]";
	}
	
	
	

}
