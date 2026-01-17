package com.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.jpa.domain.Customer;

import jakarta.transaction.Transactional;

public interface CustomerRepository extends JpaRepository<Customer, Long>{
	@Query(value="select cus from Customer cus where cus.address = ?1", nativeQuery = true)
	Customer findByAddress(String address);
	@Transactional
	/* clearAutomatically = true is to clear entity manager automatically, drop all pending changes
	   that have not been flushed to database yet. This attribute should be used carefully otherwise will lose any pending
	   changes*/
	@Modifying(clearAutomatically=true, flushAutomatically=true)
	@Query(value="INSERT into Customer(phone_no,name,age,gender,address) values (7022713753, 'Alex', 27, 'M', 'Chicago')", nativeQuery = true)
	void insert();

	@Transactional
	@Modifying(clearAutomatically=true, flushAutomatically=true)
	@Query(value = "update  Customer set address = ? " + " where phone_no = ?", nativeQuery = true)
	void addressUpdate(String address,long phoneNumber);
}

