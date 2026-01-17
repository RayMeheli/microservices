package com.apacheCamel.Component;

import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;
@Component
public class SimpleTimer extends RouteBuilder{

	@Override
	public void configure() throws Exception {
		//using timer endpoint
		from("timer:simpleTimer?period=2000")
		.log(LoggingLevel.INFO,"I am timer");
	}

}
