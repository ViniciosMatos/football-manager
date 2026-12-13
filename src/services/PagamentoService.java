package services;

import modelos.Clube;
import modelos.Jogador;

import java.util.ArrayList;

public class PagamentoService {
    public static double processarCobranca(Jogador devedor, Jogador credor, double valor) {
        if (devedor == null || valor <= 0 || devedor.isEliminado()) {
            return 0;
        }

        valor = arredondar(valor);

        double saldo = devedor.getSaldo();
        double pagamentoDisponivel = arredondar(Math.min(saldo, valor));
        double totalPago = pagamentoDisponivel;

        devedor.setSaldo(arredondar(saldo - pagamentoDisponivel));
        if (credor != null) {
            credor.creditar(pagamentoDisponivel);
        }

        double restante = arredondar(valor - pagamentoDisponivel);

        while (restante > 0 && devedor.possuiClubes()) {
            ArrayList<Clube> clubes = devedor.getClubes();
            Clube menor = clubes.get(0);

            for (int i = 1; i < clubes.size(); i++) {
                Clube atual = clubes.get(i);
                if (atual.getValorAquisicao() < menor.getValorAquisicao()) {
                    menor = atual;
                }
            }

            double venda = arredondar(menor.getValorAquisicao() / 2.0);
            devedor.removerClube(menor);

            double pagamentoVenda = arredondar(Math.min(venda, restante));
            restante = arredondar(restante - pagamentoVenda);
            totalPago = arredondar(totalPago + pagamentoVenda);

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

        return totalPago;
    }

    public static double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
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

    public static double pagarAoOutro(Jogador devedor, Jogador credor, double valor) {
        return processarCobranca(devedor, credor, valor);
    }
}
