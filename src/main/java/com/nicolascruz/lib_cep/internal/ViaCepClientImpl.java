package com.nicolascruz.lib_cep.internal;

import com.nicolascruz.lib_cep.api.CepClient;
import com.nicolascruz.lib_cep.model.CepResponse;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

class ViaCepClientImpl implements CepClient {

    private static final String BASE_URL = "https://viacep.com.br";

    private final HttpClient httpClient;

    public ViaCepClientImpl(HttpClient httpClient) {
        this.httpClient = httpClient;
    }

    @Override
    public CepResponse buscarPorCep(String cep) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/ws/" + cep + "/json"))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            return CepMapper.toCep(response.body());

        } catch (Exception e) {
            throw new RuntimeException("Erro ao consultar CEP", e);
        }
    }
}
