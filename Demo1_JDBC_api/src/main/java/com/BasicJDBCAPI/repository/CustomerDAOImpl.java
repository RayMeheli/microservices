package com.BasicJDBCAPI.repository;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

import org.apache.log4j.Logger;

import com.BasicJDBCAPI.entity.Customer;

public class CustomerDAOImpl implements CustomerDAO {

	static Logger logger = Logger.getLogger(Customer.class);
	Connection conn = null;
	PreparedStatement stmt = null;
	ResultSet rs = null;

	@Override
	public void insert(Customer customer) {
		// TODO Auto-generated method stub
		try (FileInputStream fis = new FileInputStream("resource/application.properties");) {
			Properties p = new Properties();
			p.load(fis);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public int remove(Long phoneNo) {
		// TODO Auto-generated method stub
		return 0;
	}

}
