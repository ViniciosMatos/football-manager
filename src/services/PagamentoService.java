package services;

import modelos.Clube;
import modelos.Jogador;

import java.util.ArrayList;

public class PagamentoService {
    public static void processarCobranca(Jogador devedor, Jogador credor, double valor) {
        if (devedor == null || valor <= 0 || devedor.isEliminado()) {
            return;
        }

        double saldo = devedor.getSaldo();
        double pagamentoDisponivel = Math.min(saldo, valor);

        devedor.setSaldo(saldo - pagamentoDisponivel);
        if (credor != null) {
            credor.creditar(pagamentoDisponivel);
        }

        double restante = valor - pagamentoDisponivel;

        while (restante > 0 && devedor.possuiClubes()) {
            ArrayList<Clube> clubes = devedor.getClubes();
            Clube menor = clubes.get(0);

            for (int i = 1; i < clubes.size(); i++) {
                Clube clubeAtual = clubes.get(i);
                if (clubeAtual.getValorAquisicao() < menor.getValorAquisicao()) {
                    menor = clubeAtual;
                }
            }

            double venda = menor.getValorAquisicao() / 2.0;
            devedor.removerClube(menor);

            double pagamentoVenda = Math.min(venda, restante);
            restante -= pagamentoVenda;

            if (credor != null) {
                credor.creditar(pagamentoVenda);
            }

            IO.println("Venda forçada: " + menor.getNome()
                    + " | valor recebido: R$ " + pagamentoVenda);
        }

        if (restante > 0) {
            devedor.setSaldo(0);
            devedor.setEliminado(true);

            for (Clube clube : new ArrayList<>(devedor.getClubes())) {
                devedor.removerClube(clube);
            }

            IO.println("Jogador " + devedor.getNome()
                    + " foi eliminado por falência.");
        }
    }

    public static void receberDosOutrosJogadores(Jogador jogador, double valor,
                                                 ArrayList<Jogador> jogadores) {
        for (Jogador outro : jogadores) {
            if (outro != jogador && !outro.isEliminado()) {
                pagarAoOutro(outro, jogador, valor);
            }
        }
    }

    public static void pagarAosOutrosJogadores(Jogador jogador, double valor,
                                               ArrayList<Jogador> jogadores) {
        for (Jogador outro : jogadores) {
            if (outro != jogador && !outro.isEliminado()) {
                pagarAoOutro(jogador, outro, valor);
            }
        }
    }

    public static void pagarAoOutro(Jogador devedor, Jogador credor, double valor) {
        processarCobranca(devedor, credor, valor);
    }
}
