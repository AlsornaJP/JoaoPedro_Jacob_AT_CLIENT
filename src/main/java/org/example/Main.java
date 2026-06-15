package org.example;

import java.time.LocalDate;
import java.util.List;

public class Main {

    static void main(String[] args) throws Exception {
        EquipeClient client = new EquipeClient();

        EquipeDTO novaEquipe = new EquipeDTO();
        novaEquipe.setNome("Vasco");
        novaEquipe.setSigla("VAS");
        novaEquipe.setModalidade("FUTEBOL");
        novaEquipe.setCategoria("Sub-20");
        novaEquipe.setCapitao("João");
        novaEquipe.setTecnico("Carlos");
        novaEquipe.setQuantidadeDeAtletas(22);
        novaEquipe.setFundacao(LocalDate.of(1895, 11, 17));
        novaEquipe.setStatus("PARTICIPANDO");

        String resposta = client.criar(novaEquipe);
        System.out.println("Resposta: " + resposta);

        List<EquipeDTO> equipes = client.listar();
        equipes.forEach(System.out::println);

        int id = equipes.getFirst().getId();
        EquipeDTO encontrada = client.buscarPorId(id);
        System.out.println("Equipe encontrada: " + encontrada);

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

        client.deletar(id);
        System.out.println("Equipe deletada com sucesso!");
    }
}
