import estrutura.Tabuleiro;
import modelos.CasaEspecial;
import modelos.Clube;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<CasaEspecial> casasEspeciais = new ArrayList<>();
        casasEspeciais.add(new CasaEspecial("Início", "Patrocínio"));
        casasEspeciais.add(new CasaEspecial("Sorte/Revés", "Tire uma carta"));
        casasEspeciais.add(new CasaEspecial("Folha Salarial", "Pague 1% do valor dos seus clubes"));
        casasEspeciais.add(new CasaEspecial("Premiação de Títulos", "Receba 2% do valor dos seus clubes"));

        ArrayList<Clube> clubePadrao = new ArrayList<>() {
            {
                add(new Clube("Santos", 200000, 20000));
                add(new Clube("Bahia", 280000, 28000));
                add(new Clube("Fortaleza", 310000, 31000));
                add(new Clube("Vasco da Gama", 350000, 35000));
                add(new Clube("Fluminense", 400000, 40000));
                add(new Clube("Botafogo", 450000, 45000));
                add(new Clube("Cruzeiro", 500000, 50000));
                add(new Clube("Atlético Mineiro", 550000, 55000));
                add(new Clube("Grêmio", 600000, 60000));
                add(new Clube("Internacional", 650000, 65000));
                add(new Clube("Corinthians", 850000, 85000));
                add(new Clube("São Paulo", 900000, 90000));
                add(new Clube("Palmeiras", 950000, 95000));
                add(new Clube("Flamengo", 1000000, 100000));
            }
        };

        Tabuleiro tabuleiro = new Tabuleiro(clubePadrao.size(), casasEspeciais.size());
        int totalCasas = tabuleiro.getTamanho();
        int indiceClube = 0;

        for (int posicao = 0; posicao < totalCasas; posicao++) {
            boolean casaEspecial = false;

            for (int k = 0; k < casasEspeciais.size(); k++) {
                int posicaoEspecial = Math.round(k * (float) totalCasas / casasEspeciais.size());
                if (posicao == posicaoEspecial) {
                    tabuleiro.adicionar(casasEspeciais.get(k));
                    casaEspecial = true;
                    break;
                }
            }

            if (!casaEspecial) {
                tabuleiro.adicionar(clubePadrao.get(indiceClube));
                indiceClube++;
            }
        }

        tabuleiro.exibirTabuleiro();
    }




}
