package com.aplicacao.consumindoAPI.config;

import com.aplicacao.consumindoAPI.dto.EnderecoDTO;
import com.aplicacao.consumindoAPI.service.ApiService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class Teste implements CommandLineRunner {

    private final ApiService apiService;

    // Injeção de dependência via construtor
    public Teste(ApiService apiService) {
        this.apiService = apiService;
    }

    @Override
    public void run(String... args) throws Exception {

        try {
            // Criando obj enderecoDTO e passando o endereco retornado no metodo
            EnderecoDTO enderecoDTO = apiService.getEndereco("72006885");
            // Exibe no console o endereco
            System.out.println(enderecoDTO);

        }
        catch (IOException | InterruptedException e){
            throw new RuntimeException(e);
        }


    }
}
