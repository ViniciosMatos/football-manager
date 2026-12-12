package services;

import modelos.Carta;
import modelos.Jogador;
import estrutura.Tabuleiro;
import configs.CartasPreDefinidas;

public class Jogo {
    private final Tabuleiro tabuleiro;
    private Jogador jogadorAtual;
    private int indiceJogadorAtual;
    private final Baralhoservice baralhoService;

    public Jogo(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
        this.baralhoService = new Baralhoservice();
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
            IO.println("Jogador atual: " + jogadorAtual.getNome());
            IO.println("1. Jogar turno");
            IO.println("2. Exibir tabuleiro");
            IO.println("3. Testar carta do baralho");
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
                        PartidaService.jogarTurno(jogadorAtual);
                    }
                    proximoJogador();
                    break;

                case 2:
                    tabuleiro.exibirTabuleiro();
                    break;

                case 3:
                    tirarCartaTeste();
                    break;

                case 0:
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

        do {
            indiceJogadorAtual = (indiceJogadorAtual + 1) % quantidade;
            jogadorAtual = tabuleiro.getJogadores().get(indiceJogadorAtual);
        } while (jogadorAtual.isEliminado()
                && !todosJogadoresEliminados());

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

    public void tirarCartaTeste() {
        Carta carta = baralhoService.tirarCarta();

        if (carta == null) {
            IO.println("Não há cartas disponíveis.");
            return;
        }

        baralhoService.executarEfeito(carta, jogadorAtual,
                tabuleiro.getJogadores());
    }
}
