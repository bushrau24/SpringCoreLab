package com.nit.SpringCoreCustomeAnnotationTask_4;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface BookInfo 
{
	String title();
	String author();
	double price();

}
