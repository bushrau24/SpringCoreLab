package com.nit.SpringJDBCWithAnnotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class OperationDao {

	private JdbcTemplate template;

	private static final String SQL_QUERY_FOR_GETPRODUCTPRICE = 
			"select price from ProductDetail where productName=?";

	private static final String SQL_QUERY_FOR_GETALLPRODUCT = 
			"select * from ProductDetail";

	private static final String SQL_QUERY_FOR_INSERTPRODUCT = 
			"insert into ProductDetail(productName,shippingAdd,price,quantity,placeDate) "
			+ "values(?,?,?,?,?)";

	private static final String SQL_QUERY_FOR_DELETEPRODUCT = 
			"delete from ProductDetail where productName=?";

	private static final String SQL_QUERY_FOR_UPDATEPRODUCT = 
			"update ProductDetail set shippingAdd=? , placeDate=? whereproductName=?";

	@Autowired
	public OperationDao(JdbcTemplate template)
	{
		super();
		this.template = template;
	}

	public Float getProductPrice(String name) 
	{
		return template.queryForObject(SQL_QUERY_FOR_GETPRODUCTPRICE, 
				Float.class, new Object[] { name });
	}
	
	

}
