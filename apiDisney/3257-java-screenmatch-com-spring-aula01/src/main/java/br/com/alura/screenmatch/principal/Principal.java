package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.DadosData;
import br.com.alura.screenmatch.model.DadosPersonagem;
import br.com.alura.screenmatch.service.ConsumoApi;
import br.com.alura.screenmatch.service.ConverteDados;

import java.util.Scanner;

public class Principal {
private Scanner teclado = new Scanner(System.in);

private final ConsumoApi consumoApi = new ConsumoApi();
private final ConverteDados converteDados = new ConverteDados();

private final String ENDERECO ="https://api.disneyapi.dev/character/";

public void exibirMenu(){
    System.out.println("Digite o id ");

    var id = teclado.nextLine();

    var json = consumoApi.obterDados(ENDERECO + id );
    var dadosData = converteDados.obterDados(json, DadosData.class);
    dadosData.resultado().forEach(dadosFilme -> {
        System.out.println("e isso ai p p pessoal" + dadosFilme.nomeFilmes());
    });
}



}
