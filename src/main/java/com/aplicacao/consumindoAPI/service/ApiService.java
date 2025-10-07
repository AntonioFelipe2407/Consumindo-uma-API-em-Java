package com.aplicacao.consumindoAPI.service;

import com.aplicacao.consumindoAPI.dto.EnderecoDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class ApiService {

    // Metodo retorna o endereco da API com base no Cep passado
    public EnderecoDTO getEndereco(String cep) throws Exception {

        EnderecoDTO enderecoDTO = null;

        try {
            // Instanciando um client
            HttpClient client = HttpClient.newHttpClient();
            // Criou o URI responsavel por chamar o endereco http, passando como parametro o cep
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://viacep.com.br/ws/"+ cep + "/json/")).build();
            // O client envia a requisicao e o segundo parametro define como o corpo da resposta sera retornado (String). Por fim, respose guarda o retorno da requisicao
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Responsavel por fazer a desserializacao (vai trascrever os dados retornados em Json para um objeto Java)
            ObjectMapper mapper = new ObjectMapper();
            // enderecoDto recebe os dados Json transcritos para o tipo EnderecoDTO
            enderecoDTO  = mapper.readValue(response.body(), EnderecoDTO.class);
        }
        catch (IOException | InterruptedException e) {
            System.out.println(e.getMessage());
        }

        return enderecoDTO;
    }


}
