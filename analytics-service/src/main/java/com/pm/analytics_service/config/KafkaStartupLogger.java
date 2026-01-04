//package com.pm.analytics_service.config;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.context.event.ApplicationReadyEvent;
//import org.springframework.context.event.EventListener;
//import org.springframework.stereotype.Component;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//@Component
//public class KafkaStartupLogger {
//    private static final Logger log = LoggerFactory.getLogger(KafkaStartupLogger.class);
//
//    @Value("${spring.kafka.bootstrap-servers:#{null}}")
//    private String bootstrapServers;
//
//    @EventListener(ApplicationReadyEvent.class)
//    public void onReady() {
//        log.info("Resolved spring.kafka.bootstrap-servers = {}", bootstrapServers);
//    }
//}
//
