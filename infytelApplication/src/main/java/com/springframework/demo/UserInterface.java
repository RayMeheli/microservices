package com.springframework.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springframework.config.SpringConfig;

public class UserInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext applicationContext=new AnnotationConfigApplicationContext(SpringConfig.class);
		Customer customer=applicationContext.getBean(Customer.class);
		customer.setCustomerName("Dibyendu");
		System.out.println(customer.registerCustomer(customer.getCustomerName()));
	}

}
