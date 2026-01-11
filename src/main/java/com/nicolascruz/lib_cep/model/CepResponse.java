package com.nicolascruz.lib_cep.model;

public record CepResponse(
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf
) {
}