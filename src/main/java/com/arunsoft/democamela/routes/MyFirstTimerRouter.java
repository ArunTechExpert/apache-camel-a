package com.arunsoft.democamela.routes;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.builder.RouteBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

//@Component
public class MyFirstTimerRouter extends RouteBuilder {
    @Override
    public void configure() throws Exception {
        from("timer:first-timer-a")
                .log("${body}")
                .transform().constant("My Constant Message")
                .log("${body}")
                .bean("getCurrentTimeBean")
                .process(new SimpleLoggingProcessor() )
                //.transform().constant("Time now is "+ LocalDateTime.now())
                .to("log:first-timer-a");

    }
}

//@Component
class GetCurrentTimeBean{
    public String getCurrentTime(){
        return "Time now is " + LocalDateTime.now();
    }
}

class SimpleLoggingProcessor implements Processor {
    private Logger logger = LoggerFactory.getLogger(SimpleLoggingProcessor.class);
    public void process(Exchange exchange) throws Exception {
        logger.info("SimpleLoggingProcessor {}",exchange);
    }
}
