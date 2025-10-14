package com.rashed.tcptxn.service;

import com.rashed.tcptxn.config.TcpServerConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.stereotype.Service;

/*****************************************
 * @author - Md. Rashedul Ghani
 * @email - r23ghani@gmail.com
 * @date - 9/29/2025 at 12:32 PM
 ******************************************
 */

@RequiredArgsConstructor
@Service
@Slf4j
public class VisaTcpHandlerService {

    @ServiceActivator(inputChannel = TcpServerConfig.VISA_CHANNEL)
    public byte[] handleTcpMessage(byte[] message) {
        log.info("=====================================");
        log.info("Received Visa TCP message: \n{}", message);
//        try {
//
//        } catch ( Exception e ) {
//            log.error(e.getMessage());
//        }
        return message;
    }
}
