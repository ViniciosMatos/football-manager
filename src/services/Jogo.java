package services;

import configs.CartasPreDefinidas;
import configs.ConfiguracoesPadrao;
import estrutura.FilaHistorico;
import estrutura.Tabuleiro;
import modelos.Carta;
import modelos.Jogador;
import modelos.RegistroTurno;
import modelos.ResultadoTurno;

public class Jogo {
    private final Tabuleiro tabuleiro;
    private Jogador jogadorAtual;
    private int indiceJogadorAtual;
    private int rodadaAtual;
    private final Baralhoservice baralhoService;
    private final FilaHistorico filaHistorico;

    public Jogo(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
        this.baralhoService = new Baralhoservice();
        this.filaHistorico = new FilaHistorico(
                ConfiguracoesPadrao.getCapacidadeHistorico());
        PartidaService.configurarSemente(ConfiguracoesPadrao.getSemente());
        this.rodadaAtual = 1;
    }

    public void iniciarJogo() {
        if (tabuleiro.getJogadores().isEmpty()) {
            IO.println("Não há jogadores cadastrados.");
            return;
        }

        indiceJogadorAtual = 0;
        jogadorAtual = tabuleiro.getJogadores().get(indiceJogadorAtual);

        Carta[] cartas = CartasPreDefinidas.criarCartasPreDefinidas();
        baralhoService.montarBaralho(cartas);

        IO.println("Jogo iniciado!");
        menu();
    }

    public void menu() {
        boolean jogando = true;

        while (jogando) {
            IO.println("\n=== Partida ===");
            IO.println("Rodada: " + rodadaAtual);
            IO.println("Jogador atual: " + jogadorAtual.getNome());
            IO.println("1. Jogar turno");
            IO.println("2. Exibir tabuleiro");
            IO.println("3. Exibir estado dos jogadores");
            IO.println("4. Exibir histórico de turnos");
            IO.println("0. Encerrar partida");

            int opcao;

            try {
                opcao = Integer.parseInt(IO.readln("Opção: "));
            } catch (NumberFormatException e) {
                IO.println("Opção inválida.");
                continue;
            }

            switch (opcao) {
                case 1:
                    if (!jogadorAtual.isEliminado()) {
                        double saldoAntes = jogadorAtual.getSaldo();
                        ResultadoTurno resultado =
                                PartidaService.jogarTurno(jogadorAtual,
                                        baralhoService,
                                        tabuleiro.getJogadores());
                        double saldoDepois = jogadorAtual.getSaldo();

                        RegistroTurno registro = new RegistroTurno(
                                rodadaAtual,
                                jogadorAtual.getNome(),
                                resultado.getDado1(),
                                resultado.getDado2(),
                                resultado.getCasaDestino(),
                                resultado.getEfeito(),
                                saldoAntes,
                                saldoDepois);

                        filaHistorico.adicionar(registro);
                    }

                    if (deveEncerrar()) {
                        encerrrarPartida();
                        jogando = false;
                        break;
                    }

                    proximoJogador();
                    break;

                case 2:
                    tabuleiro.exibirTabuleiro();
                    break;

                case 3:
                    exibirEstadoJogadores();
                    break;

                case 4:
                    filaHistorico.exibir();
                    break;

                case 0:
                    encerrrarPartida();
                    jogando = false;
                    break;

                default:
                    IO.println("Opção inválida.");
            }
        }
    }

    public void proximoJogador() {
        int quantidade = tabuleiro.getJogadores().size();

        if (quantidade == 0) {
            return;
        }

        int indiceAnterior = indiceJogadorAtual;

        do {
            indiceJogadorAtual = (indiceJogadorAtual + 1) % quantidade;
            jogadorAtual = tabuleiro.getJogadores().get(indiceJogadorAtual);
        } while (jogadorAtual.isEliminado()
                && !todosJogadoresEliminados());

        if (!jogadorAtual.isEliminado()
                && indiceJogadorAtual <= indiceAnterior) {
            rodadaAtual++;
        }

        if (jogadorAtual.isEliminado()) {
            IO.println("Não há jogadores ativos.");
        }
    }

    public boolean todosJogadoresEliminados() {
        for (Jogador jogador : tabuleiro.getJogadores()) {
            if (!jogador.isEliminado()) {
                return false;
            }
        }
        return true;
    }

    public void exibirEstadoJogadores() {
        IO.println("\n=== Estado dos Jogadores ===");
        for (Jogador jogador : tabuleiro.getJogadores()) {
            String status = jogador.isEliminado() ? "Eliminado" : "Ativo";
            String nomesClubes = "Nenhum";
            if (jogador.possuiClubes()) {
                nomesClubes = "";
                for (int i = 0; i < jogador.getClubes().size(); i++) {
                    if (i > 0) {
                        nomesClubes += ", ";
                    }
                    nomesClubes += jogador.getClubes().get(i).getNome();
                }
            }

            IO.println("Jogador: " + jogador.getNome()
                    + " | Saldo: R$ " + jogador.getSaldo()
                    + " | Clubes: " + nomesClubes
                    + " | Status: " + status);
        }
    }

    public boolean deveEncerrar() {
        if (rodadaAtual >= ConfiguracoesPadrao.getNumRodadas()) {
            return true;
        }

        int jogadoresAtivos = 0;
        for (Jogador jogador : tabuleiro.getJogadores()) {
            if (!jogador.isEliminado()) {
                jogadoresAtivos++;
            }
        }

        return jogadoresAtivos <= 1;
    }

    public void encerrrarPartida() {
        IO.println("\nA partida foi encerrada.");
        RelatorioService.exibirRelatorio(
                tabuleiro.getJogadores(), filaHistorico,
                tabuleiro.getClubes());
    }
}

