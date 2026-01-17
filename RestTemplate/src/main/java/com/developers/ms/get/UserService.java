package com.developers.ms.get;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserService {
	@Autowired
	RestTemplate restTemplate;

	public User getUserById(int id) {

		String url="https://api.example.com/users/" + id;
		return restTemplate.getForObject(url, User.class, Map.of("id", 10));
	}


}
