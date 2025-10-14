package com.rashed.tcptxn.listener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.integration.ip.tcp.connection.TcpConnectionEvent;
import org.springframework.stereotype.Component;

/*****************************************
 * @author - Md. Rashedul Ghani
 * @email - r23ghani@gmail.com
 * @date - 9/29/2025 at 1:28 PM
 ******************************************
 */

@Component
@Slf4j
public class TcpConnectionListener implements ApplicationListener<TcpConnectionEvent> {

    @Override
    public void onApplicationEvent(TcpConnectionEvent event) {
        log.info("TCP Connection Event: {} - Connection ID: {}",
                event.getClass().getSimpleName(),
                event.getConnectionId());

        if (event instanceof org.springframework.integration.ip.tcp.connection.TcpConnectionOpenEvent) {
            log.info("✓ Client connected from: {}", event.getConnectionFactoryName());
        } else if (event instanceof org.springframework.integration.ip.tcp.connection.TcpConnectionCloseEvent) {
            log.info("✗ Client disconnected: {}", event.getConnectionId());
        } else if (event instanceof org.springframework.integration.ip.tcp.connection.TcpConnectionExceptionEvent) {
            log.error("✗ Connection error: {}", event.toString());
        }
    }
}
