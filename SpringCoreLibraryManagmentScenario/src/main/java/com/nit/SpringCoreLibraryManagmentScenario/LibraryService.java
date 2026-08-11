package com.nit.SpringCoreLibraryManagmentScenario;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibraryService 
{
     
	private List<Library> libraries;

	public List<Library> getLibraries() 
	{
		return libraries;
	}

	public void setLibraries(List<Library> libraries)
	{
		this.libraries = libraries;
	}
	
	
    
	public Map<String, Integer> getCodeAndName()
	{
		Map<String, Integer> result=new HashMap<>();
		for(Library lib:libraries)
		{
			result.put(lib.getLibraryName(),lib.getLibraryCode());
		}
				
		return result;
		
	}
	
	
	public Library getDetails(int libraryCode)
	{
		Library result = null;
		for(Library lib:libraries)
		{
			if(lib.getLibraryCode()==libraryCode)
			{
				result = lib;
			}
		}
		return result;
		
	}
	

	@Override
	public String toString() 
	{
		return "LibraryService [libraries=" + libraries + "]";
	}
	
	
}