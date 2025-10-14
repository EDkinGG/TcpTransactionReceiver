package com.rashed.tcptxn.config;

import com.rashed.tcptxn.serializer.AsciiLengthHandlerSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.ip.tcp.TcpInboundGateway;
import org.springframework.integration.ip.tcp.connection.TcpNetServerConnectionFactory;
import org.springframework.integration.ip.tcp.serializer.ByteArrayLengthHeaderSerializer;
import org.springframework.messaging.MessageChannel;

/*****************************************
 * @author - Md. Rashedul Ghani
 * @email - r23ghani@gmail.com
 * @date - 9/29/2025 at 12:14 PM
 ******************************************
 */
@Configuration
public class TcpServerConfig {

    // Channel name constants
    public static final String VISA_CHANNEL = "visaChannel";
    public static final String CUP_CHANNEL = "cupChannel";

    private static final int VISA_TCP_PORT = 8888;
    private static final int CUP_TCP_PORT = 7777;
    private static final int VISA_HEADER_SIZE = 2;
    private static final int CUP_HEADER_SIZE = 4;
    private static final int DEFAULT_MAX_MESSAGE_SIZE = 65536;

    // ============= VISA Configuration =============

    @Bean
    public TcpNetServerConnectionFactory visaServerConnectionFactory(){
        TcpNetServerConnectionFactory factory = new TcpNetServerConnectionFactory(VISA_TCP_PORT);

        ByteArrayLengthHeaderSerializer serializer = new ByteArrayLengthHeaderSerializer(VISA_HEADER_SIZE);
        serializer.setMaxMessageSize(DEFAULT_MAX_MESSAGE_SIZE);

        factory.setSerializer(serializer);
        factory.setDeserializer(serializer);

        // Additional recommended settings
        factory.setSoTimeout(120000); // 2 minutes
        factory.setSoKeepAlive(true);
        factory.setBacklog(50);
        factory.setSingleUse(false);
        factory.setLookupHost(false);

        return factory;
    }

    @Bean(name = VISA_CHANNEL)
    public MessageChannel visaTcpInputChannel(){
        return new DirectChannel();
    }

    @Bean
    public TcpInboundGateway visaInboundGateway(){
        TcpInboundGateway gateway = new TcpInboundGateway();
        gateway.setConnectionFactory(visaServerConnectionFactory());
        gateway.setRequestChannel(visaTcpInputChannel());
        gateway.setAutoStartup(true);
        return gateway;
    }

    // ============= China Union Pay Configuration =============

    @Bean
    public TcpNetServerConnectionFactory cupServerConnectionFactory(){
        TcpNetServerConnectionFactory factory = new TcpNetServerConnectionFactory(CUP_TCP_PORT);

        AsciiLengthHandlerSerializer serializer = new AsciiLengthHandlerSerializer(CUP_HEADER_SIZE);
        serializer.setMaxMessageSize(DEFAULT_MAX_MESSAGE_SIZE);

        factory.setSerializer(serializer);
        factory.setDeserializer(serializer);

        // Additional recommended settings
        factory.setSoTimeout(120000);
        factory.setSoKeepAlive(true);
        factory.setBacklog(50);
        factory.setSingleUse(false);
        factory.setLookupHost(false);

        return factory;
    }

    @Bean(name = CUP_CHANNEL)
    public MessageChannel cupTcpInputChannel(){
        return new DirectChannel();
    }

    @Bean
    public TcpInboundGateway cupInboundGateway(){
        TcpInboundGateway gateway = new TcpInboundGateway();
        gateway.setConnectionFactory(cupServerConnectionFactory());
        gateway.setRequestChannel(cupTcpInputChannel());
        gateway.setAutoStartup(true);
        return gateway;
    }
}