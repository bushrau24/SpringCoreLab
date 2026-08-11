package com.nit.SpringCoreCustomeAnnotationTask_1;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface EmployeeInfo 
{
	int id();
	String name();
	String department();

}
