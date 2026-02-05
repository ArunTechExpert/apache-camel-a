package com.arunsoft.democamela.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

//@Component
public class EipPattern extends RouteBuilder{

	@Override
	public void configure() throws Exception {

//		from("timer:multicast?period=10000")
//		.multicast()
//		.to("log:somthing1")
//		.to("log:somthing2");
		
//		from("file:files/csv")
//		.unmarshal().csv()
//		.split(body())
//		.to("activemq:split-queue");
		
		from("file:files/csv")
		.convertBodyTo(String.class)
		.split(body(),",")
		.to("activemq:split-queue");
	}

}
