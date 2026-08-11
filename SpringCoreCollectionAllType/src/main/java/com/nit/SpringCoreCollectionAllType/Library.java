package com.nit.SpringCoreCollectionAllType;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

public class Library 
{
	private ArrayList<String> title;
	private Set<String> emailId;
	private Map<String, Integer> ISBN;
	
	
	public Library()
	{
		
	}


	public Library(ArrayList<String> title, Set<String> emailId, Map<String, Integer> iSBN) {
		super();
		this.title = title;
		this.emailId = emailId;
		ISBN = iSBN;
	}


	public ArrayList<String> getTitle() {
		return title;
	}


	public void setTitle(ArrayList<String> title) {
		this.title = title;
	}


	public Set<String> getEmailId() {
		return emailId;
	}


	public void setEmailId(Set<String> emailId) {
		this.emailId = emailId;
	}


	public Map<String, Integer> getISBN() {
		return ISBN;
	}


	public void setISBN(Map<String, Integer> iSBN) {
		ISBN = iSBN;
	}


	@Override
	public String toString() {
		return "Library [title=" + title + ", emailId=" + emailId + ", ISBN=" + ISBN + "]";
	}
	
	
	

}
