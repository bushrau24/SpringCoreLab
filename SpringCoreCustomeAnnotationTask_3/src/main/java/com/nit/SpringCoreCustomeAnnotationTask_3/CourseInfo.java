package com.nit.SpringCoreCustomeAnnotationTask_3;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface CourseInfo 
{
	String courseName();
	String trainer();
	int duration();

}
