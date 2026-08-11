package com.nit.PracticeTask_5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.core.env.Environment;

@Configuration
@PropertySources({
	@PropertySource("classpath:com/nit/PracticeTask_5/employee1.properties"),
	@PropertySource("classpath:com/nit/PracticeTask_5/employee2.properties")
})
@ComponentScan(basePackages = "com.nit.PracticeTask_5")
public class AppConfig 
{
	 @Autowired
	    private Environment env;

	    @Bean
	    public Employee employee()
	    {

	        Employee emp = new Employee();

	        emp.setEmpName(env.getProperty("EmployeeName"));
	        emp.setDepartment(env.getProperty("Department"));
	        emp.setEmpId(Integer.parseInt(env.getProperty("EmployeeId")));
	        emp.setEmpSalary(Double.parseDouble(env.getProperty("EmployeeSalary")));
	        emp.setExperience(Integer.parseInt(env.getProperty("Experience")));

	        return emp;
	

        }
}
