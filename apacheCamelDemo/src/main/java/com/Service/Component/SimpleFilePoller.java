package com.Service.Component;


import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.dataformat.beanio.BeanIODataFormat;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.Bean.Employee;
@Component
public class SimpleFilePoller extends RouteBuilder {
	org.slf4j.Logger logger=LoggerFactory.getLogger(getClass());
	BeanIODataFormat inboundDataFormat = new BeanIODataFormat("InboundMessageBeanIo.xml","inboundMessageStream");

	@Override
	public void configure() throws Exception {
		from("file:src/data/input?filename=inputFile.txt").routeId("LegacyFileMoveRouteId")
		//.unmarshal(inboundDataFormat)
		.process(exchange->{
			Employee data=exchange.getIn().getBody(Employee.class);
			logger.info("data = "+ data);
		}).

		to("file:src/data/output?filename=outputFile.txt")	;
	}

}
