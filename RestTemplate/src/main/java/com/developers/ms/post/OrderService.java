package com.developers.ms.post;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {
	@Autowired
	RestTemplate restTemplate;

	public String createOrder(Order order) {
		String url="https://api.example.com/orders";
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		HttpEntity<Order>  https=new HttpEntity<>(order,headers);
		ResponseEntity<String> response=restTemplate.postForEntity(url, https, String.class);
		return response.getBody();

	}

}
