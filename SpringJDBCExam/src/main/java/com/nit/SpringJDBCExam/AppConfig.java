package com.nit.SpringJDBCExam;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = "com.nit.SpringJDBCExam")
@PropertySource("classpath:db.properties")
public class AppConfig {
	@Autowired
	private Environment environment;

	@Bean
	public DataSource dataSource() {
		DriverManagerDataSource dm = new DriverManagerDataSource();
		dm.setDriverClassName(environment.getProperty("jdbc.driver"));
		dm.setUrl(environment.getProperty("jdbc.url"));
		dm.setUsername(environment.getProperty("jdbc.username"));
		dm.setPassword(environment.getProperty("jdbc.password"));
		return dm;

	}

	@Bean
	public JdbcTemplate jdbcTemplate() {
		return new JdbcTemplate(dataSource());
	}

}
