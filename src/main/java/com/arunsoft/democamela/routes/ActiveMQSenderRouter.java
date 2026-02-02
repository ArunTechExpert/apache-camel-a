package com.arunsoft.democamela.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

//@Component
public class ActiveMQSenderRouter extends RouteBuilder {
    @Override
    public void configure() throws Exception {
//        from("timer:active-mq-timer?period=10000")
//                .log("${body}")
//                .transform().constant("ActiveMQ sender")
//                .to("activemq:my-activemq-queue");

        from("file:files/json")
                .log("${body}")
                //.transform().constant("ActiveMQ sender")
                .to("activemq:my-activemq-queue");
    }
}
