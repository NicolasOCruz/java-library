package com.nicolascruz.lib_cep.api;

import com.nicolascruz.lib_cep.internal.CepClientBuilder;
import com.nicolascruz.lib_cep.model.CepResponse;

public interface CepClient {
    CepResponse buscarPorCep(String cep);

    static CepClientBuilder builder() {
        return new CepClientBuilder();
    }
}
