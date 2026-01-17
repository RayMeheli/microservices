package com.limitService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.limitService.bean.Limits;
import com.limitService.configuration.Configuration;

@RestController
public class LimitServiceController {
	@Autowired
	Configuration configuration;
	@GetMapping("/limits")
	public Limits retriveLimit() {
		return new Limits(configuration.getMin(), configuration.getMax());
	}
}
