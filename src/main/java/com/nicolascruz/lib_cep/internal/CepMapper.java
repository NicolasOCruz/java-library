package com.nicolascruz.lib_cep.internal;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nicolascruz.lib_cep.model.CepResponse;

final class CepMapper {

    private CepMapper() {
    }

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public static CepResponse toCep(String json) {
        try {
            return MAPPER.readValue(json, CepResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao converter JSON para Cep", e);
        }
    }

}
