package com.rashed.tcptxn.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.ip.tcp.TcpInboundGateway;

import jakarta.annotation.PostConstruct;

/**
 * Ensures Spring Integration components are properly initialized
 */
@Configuration
@EnableIntegration
@Slf4j
public class IntegrationConfig {

    @Autowired(required = false)
    private TcpInboundGateway visaInboundGateway;

    @Autowired(required = false)
    private TcpInboundGateway cupInboundGateway;

    @PostConstruct
    public void init() {
        log.info("========================================");
        log.info("Spring Integration Configuration");
        log.info("========================================");

        if (visaInboundGateway != null) {
            log.info("✓ Visa Inbound Gateway: {}", visaInboundGateway.getComponentName());
            log.info("  Auto Startup: {}", visaInboundGateway.isAutoStartup());
            log.info("  Running: {}", visaInboundGateway.isRunning());

            if (!visaInboundGateway.isRunning()) {
                log.warn("⚠ Visa gateway not running, attempting to start...");
                try {
                    visaInboundGateway.start();
                    log.info("✓ Visa gateway started successfully");
                } catch (Exception e) {
                    log.error("✗ Failed to start Visa gateway", e);
                }
            }
        } else {
            log.error("✗ Visa Inbound Gateway is NULL!");
        }

        if (cupInboundGateway != null) {
            log.info("✓ CUP Inbound Gateway: {}", cupInboundGateway.getComponentName());
            log.info("  Auto Startup: {}", cupInboundGateway.isAutoStartup());
            log.info("  Running: {}", cupInboundGateway.isRunning());

            if (!cupInboundGateway.isRunning()) {
                log.warn("⚠ CUP gateway not running, attempting to start...");
                try {
                    cupInboundGateway.start();
                    log.info("✓ CUP gateway started successfully");
                } catch (Exception e) {
                    log.error("✗ Failed to start CUP gateway", e);
                }
            }
        } else {
            log.error("✗ CUP Inbound Gateway is NULL!");
        }

        log.info("========================================");
    }
}