package services;

import estrutura.FilaHistorico;
import modelos.Jogador;
import modelos.Clube;

import java.util.ArrayList;

public class RelatorioService {
    public static void exibirRelatorio(ArrayList<Jogador> jogadores,
                                       FilaHistorico historico,
                                       ArrayList<Clube> clubes) {
        if (jogadores == null || jogadores.isEmpty()) {
            IO.println("Não há jogadores para gerar o relatório.");
            return;
        }

        ArrayList<Jogador> ranking = new ArrayList<>(jogadores);

        for (int i = 1; i < ranking.size(); i++) {
            Jogador atual = ranking.get(i);
            int j = i - 1;

            while (j >= 0 && comparar(atual, ranking.get(j)) < 0) {
                ranking.set(j + 1, ranking.get(j));
                j--;
            }

            ranking.set(j + 1, atual);
        }

        IO.println("\n========== RELATÓRIO FINAL ==========");

        for (int i = 0; i < ranking.size(); i++) {
            Jogador jogador = ranking.get(i);
            IO.println((i + 1) + "º - " + jogador.getNome()
                    + " | Patrimônio: R$ " + jogador.getPatrimonioTotal()
                    + " | Saldo: R$ " + jogador.getSaldo()
                    + " | Temporadas: " + jogador.getTemporadas()
                    + " | Clubes: " + jogador.getClubes().size()
                    + " | Taxas recebidas: R$ " + jogador.getTaxasRecebidas()
                    + (jogador.isEliminado() ? " | Eliminado" : " | Ativo"));
        }

        Jogador campeao = ranking.get(0);
        IO.println("\nCampeão: " + campeao.getNome()
                + " (maior patrimônio, desempate por saldo)");

        Jogador maiorArrecadador = ranking.get(0);
        for (Jogador jogador : ranking) {
            if (jogador.getTaxasRecebidas()
                    > maiorArrecadador.getTaxasRecebidas()) {
                maiorArrecadador = jogador;
            }
        }

        IO.println("Jogador que mais arrecadou em taxas: "
                + maiorArrecadador.getNome()
                + " (R$ " + maiorArrecadador.getTaxasRecebidas() + ")");

        if (clubes != null) {
            Clube clubeMaiorTaxa = null;

            for (Clube clube : clubes) {
                if (clubeMaiorTaxa == null
                        || clube.getTotalTaxaCobrada()
                        > clubeMaiorTaxa.getTotalTaxaCobrada()) {
                    clubeMaiorTaxa = clube;
                }
            }

            if (clubeMaiorTaxa != null
                    && clubeMaiorTaxa.getTotalTaxaCobrada() > 0) {
                IO.println("Clube que mais cobrou taxas de mando: "
                        + clubeMaiorTaxa.getNome()
                        + " (R$ "
                        + clubeMaiorTaxa.getTotalTaxaCobrada() + ")");
            }
        }

        if (historico != null) {
            IO.println();
            historico.exibir();
        }
    }

    public static void exibirRelatorio(ArrayList<Jogador> jogadores,
                                       FilaHistorico historico) {
        exibirRelatorio(jogadores, historico, null);
    }

    private static int comparar(Jogador a, Jogador b) {
        if (a.isEliminado() && !b.isEliminado()) {
            return 1;
        }

        if (!a.isEliminado() && b.isEliminado()) {
            return -1;
        }

        double patrimonioA = a.getPatrimonioTotal();
        double patrimonioB = b.getPatrimonioTotal();

        if (patrimonioA > patrimonioB) {
            return -1;
        }

        if (patrimonioA < patrimonioB) {
            return 1;
        }

        if (a.getSaldo() > b.getSaldo()) {
            return -1;
        }

        if (a.getSaldo() < b.getSaldo()) {
            return 1;
        }

        return 0;
    }
}
