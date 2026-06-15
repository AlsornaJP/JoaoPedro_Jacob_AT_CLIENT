package org.example;

import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;

public class EquipeClient {

    private static final String BASE_URL = "http://localhost:8080/equipes";

    private final HttpClient http = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public String criar(EquipeDTO dto) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(dto)))
                .build();

        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());

        if (response.statusCode() == 201) return response.body();

        throw new RuntimeException("Erro ao criar equipe: " + response.statusCode() + " - " + response.body());
    }

    public List<EquipeDTO> listar() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());

        if (response.statusCode() == 200)
            return Arrays.asList(mapper.readValue(response.body(), EquipeDTO[].class));

        throw new RuntimeException("Erro ao listar equipes: " + response.statusCode() + " - " + response.body());
    }

    public EquipeDTO buscarPorId(int id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .GET()
                .build();

        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());

        if (response.statusCode() == 200)
            return mapper.readValue(response.body(), EquipeDTO.class);

        throw new RuntimeException("Erro ao buscar equipe: " + response.statusCode() + " - " + response.body());
    }

    public EquipeDTO atualizar(int id, EquipeDTO dto) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(dto)))
                .build();

        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());

        if (response.statusCode() == 200)
            return mapper.readValue(response.body(), EquipeDTO.class);

        throw new RuntimeException("Erro ao atualizar equipe: " + response.statusCode() + " - " + response.body());
    }

    public void deletar(int id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());

        if (response.statusCode() != 204)
            throw new RuntimeException("Erro ao deletar equipe: " + response.statusCode() + " - " + response.body());
    }
}
