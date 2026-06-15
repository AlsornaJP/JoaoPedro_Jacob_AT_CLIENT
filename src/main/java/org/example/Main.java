package org.example;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {
        EquipeClient client = new EquipeClient();

        // Request 1: POST - criar nova equipe
        EquipeDTO novaEquipe = new EquipeDTO();
        novaEquipe.setNome("Flamengo");
        novaEquipe.setSigla("FLA");
        novaEquipe.setModalidade("FUTEBOL");
        novaEquipe.setCategoria("Sub-20");
        novaEquipe.setCapitao("João");
        novaEquipe.setTecnico("Carlos");
        novaEquipe.setQuantidadeDeAtletas(22);
        novaEquipe.setFundacao(LocalDate.of(1895, 11, 17));
        novaEquipe.setStatus("PARTICIPANDO");

        String resposta = client.criar(novaEquipe);
        System.out.println("Resposta: " + resposta);

        // Request 2: GET - listar todas as equipes
        List<EquipeDTO> equipes = client.listar();
        equipes.forEach(System.out::println);

        // Request 3: GET /{id} - buscar equipe pelo ID
        int id = equipes.get(0).getId();
        EquipeDTO encontrada = client.buscarPorId(id);
        System.out.println("Equipe encontrada: " + encontrada);

        // Request 4: PUT /{id} - atualizar dados da equipe
        EquipeDTO atualizacao = new EquipeDTO();
        atualizacao.setNome(encontrada.getNome());
        atualizacao.setSigla(encontrada.getSigla());
        atualizacao.setModalidade(encontrada.getModalidade());
        atualizacao.setCategoria("Sub-17");
        atualizacao.setCapitao("Pedro");
        atualizacao.setTecnico("Roberto");
        atualizacao.setQuantidadeDeAtletas(18);
        atualizacao.setFundacao(encontrada.getFundacao());
        atualizacao.setStatus("ELIMINADO");

        EquipeDTO atualizada = client.atualizar(id, atualizacao);
        System.out.println("Equipe atualizada: " + atualizada);

        // Request 5: DELETE /{id} - deletar a equipe
        client.deletar(id);
        System.out.println("Equipe deletada com sucesso!");
    }
}
