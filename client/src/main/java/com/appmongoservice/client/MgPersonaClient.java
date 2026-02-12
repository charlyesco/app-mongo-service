package com.appmongoservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import com.appmongoservice.api.MgPersonaController;

@FeignClient(name = "persona-client", url = MgPersonaClientConfiguration.PERSONA_CLIENT_URL)
public interface MgPersonaClient extends MgPersonaController {

}
