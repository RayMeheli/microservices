package com.BasicJDBCAPI.repository;

import com.BasicJDBCAPI.entity.Customer;

public interface CustomerDAO {
public void insert(Customer customer);
public int remove(Long phoneNo);
}
