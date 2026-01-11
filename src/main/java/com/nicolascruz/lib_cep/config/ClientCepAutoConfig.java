package com.nicolascruz.lib_cep.config;

import com.nicolascruz.lib_cep.api.CepClient;
import com.nicolascruz.lib_cep.impl.ViaCepClientImpl;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@AutoConfiguration
public class ClientCepAutoConfig {

    @Bean
    public WebClient viaCepWebClient() {
        return WebClient.builder()
                .baseUrl("https://viacep.com.br/ws")
                .build();
    }

    @Bean
    public CepClient cepClient(WebClient viaCepWebClient) {
        return new ViaCepClientImpl(viaCepWebClient);
    }
}
