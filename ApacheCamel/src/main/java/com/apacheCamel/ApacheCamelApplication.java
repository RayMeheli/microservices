package com.apacheCamel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class ApacheCamelApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApacheCamelApplication.class, args);
		//		Main main = new Main();
		//
		//		main.addRouteBuilder(new RouteBuilder() {
		//			@Override
		//			public void configure() throws Exception {
		//				from("file:data/inbox?recursive=true")
		//				.process(new MyProcessor())
		//				.to("jms:queue/orders");
		//			}
		//		});
		//		main.run();


	}
}