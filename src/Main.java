import estrutura.Menu;
import estrutura.Tabuleiro;
import modelos.CasaEspecial;
import modelos.Clube;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Clube[] clubesPadrao = new Clube[] {
            new Clube("Santos", 200000, 20000),
            new Clube("Bahia", 280000, 28000),
            new Clube("Fortaleza", 310000, 31000),
            new Clube("Vasco da Gama", 350000, 35000),
            new Clube("Fluminense", 400000, 40000),
            new Clube("Botafogo", 450000, 45000),
            new Clube("Cruzeiro", 500000, 50000),
            new Clube("Atlético Mineiro", 550000, 55000),
            new Clube("Grêmio", 600000, 60000),
            new Clube("Internacional", 650000, 65000),
            new Clube("Corinthians", 850000, 85000),
            new Clube("São Paulo", 900000, 90000),
            new Clube("Palmeiras", 950000, 95000),
            new Clube("Flamengo", 1000000, 100000)
        };

        Tabuleiro tabuleiro = new Tabuleiro();
        tabuleiro.criarTabuleiro(clubesPadrao);



        tabuleiro.exibirTabuleiro();

        Menu.exibirMenu();



    }




}
