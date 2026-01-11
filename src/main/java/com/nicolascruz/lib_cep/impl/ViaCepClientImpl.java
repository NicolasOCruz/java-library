package com.nicolascruz.lib_cep.impl;

import com.nicolascruz.lib_cep.api.CepClient;
import com.nicolascruz.lib_cep.model.CepResponse;
import org.springframework.web.reactive.function.client.WebClient;

public class ViaCepClientImpl implements CepClient {

    private final WebClient webClient;

    public ViaCepClientImpl(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public CepResponse buscarPorCep(String cep) {
        return webClient.get()
                .uri("/{cep}/json", cep)
                .retrieve()
                .bodyToMono(CepResponse.class)
                .block();
    }
}
