package com.appmongoservice.client;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(clients = { MgPersonaClient.class })
public class MgPersonaClientConfiguration {

    public static final String PERSONA_CLIENT_URL = "${api.persona.url:http://localhost:8080}";

}
