//package com.Service;
//
//import org.apache.camel.CamelContext;
//import org.apache.camel.EndpointInject;
//import org.apache.camel.component.mock.MockEndpoint;
//import org.apache.camel.test.junit5.params.Test;
//import org.apache.camel.test.spring.junit5.CamelSpringBootTest;
//import org.apache.camel.test.spring.junit5.UseAdviceWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//@CamelSpringBootTest
//@SpringBootTest
//@UseAdviceWith
//class ApacheCamelDemoApplicationTests {
//
//	@Autowired
//	CamelContext context;
//
//	@EndpointInject("mock:result")
//	protected MockEndpoint mockEndpoint;
//	@Test
//	public void testTimerRoute() throws Exception{
//		String expectedBody="I am timer";
//		mockEndpoint.expectedBodiesReceived(expectedBody);
//		mockEndpoint.expectedMinimumMessageCount(1);
//	}
//
//
//}
