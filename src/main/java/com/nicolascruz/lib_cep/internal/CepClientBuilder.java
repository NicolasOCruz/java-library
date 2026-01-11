package com.nicolascruz.lib_cep.internal;
import com.nicolascruz.lib_cep.api.CepClient;

import java.net.http.HttpClient;
import java.time.Duration;

public class CepClientBuilder {
    private Duration timeout = Duration.ofSeconds(5);

    public CepClient build() {
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(timeout)
                .build();

        return new ViaCepClientImpl(httpClient);
    }
}
