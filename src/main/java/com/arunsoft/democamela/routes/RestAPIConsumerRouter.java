package com.arunsoft.democamela.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

//@Component
public class RestAPIConsumerRouter   extends RouteBuilder {

    @Override
    public void configure() throws Exception {
        restConfiguration().host("localhost").port(8081);

        from("timer:rest-api-consumer?period=5000")
                .log("${body}")
                .to("rest:get:/currency-exchange/from/JAP/to/INR")
                .log("${body}");


    }
}
