package services;

import estrutura.Posicao;
import estrutura.Tabuleiro;
import interfaces.ITipoCasa;
import modelos.Carta;
import modelos.CasaEspecial;
import modelos.Jogador;

import java.util.Random;

public class Baralhoservice {
    private Carta topoBaralho;
    private Carta topoDescarte;
    private final Random random;

    public Baralhoservice() {
        this.random = new Random();
    }

    public void montarBaralho(Carta[] cartas) {
        embaralhar(cartas);

        topoBaralho = null;
        for (Carta carta : cartas) {
            carta.setProximaCarta(topoBaralho);
            topoBaralho = carta;
        }
    }

    public void embaralhar(Carta[] cartas) {
        for (int i = cartas.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            Carta temporaria = cartas[i];
            cartas[i] = cartas[j];
            cartas[j] = temporaria;
        }
    }

    public Carta tirarCarta() {
        if (isVazio()) {
            reabastecer();
        }

        if (isVazio()) {
            return null;
        }

        Carta carta = topoBaralho;
        topoBaralho = topoBaralho.getProximaCarta();
        carta.setProximaCarta(topoDescarte);
        topoDescarte = carta;

        return carta;
    }

    public void reabastecer() {
        int quantidade = 0;
        Carta atual = topoDescarte;

        while (atual != null) {
            quantidade++;
            atual = atual.getProximaCarta();
        }

        if (quantidade == 0) {
            return;
        }

        Carta[] cartas = new Carta[quantidade];
        atual = topoDescarte;

        for (int i = 0; i < quantidade; i++) {
            cartas[i] = atual;
            atual = atual.getProximaCarta();
        }

        topoDescarte = null;

        for (Carta carta : cartas) {
            carta.setProximaCarta(null);
        }

        montarBaralho(cartas);
    }

    public boolean isVazio() {
        return topoBaralho == null;
    }

    public void executarEfeito(Carta carta, Jogador jogador) {
        IO.print(carta.isSorte() ? "SORTE!! - " : "AZAR... - ");
        IO.println(carta.getDescricao());

        switch (carta.getId()) {
            case 1:
                jogador.creditar(50000);
                break;
            case 2:
                PartidaService.avancarJogador(jogador, 3);
                break;
            case 3:
                avancarAteInicio(jogador);
                break;
            case 4:
                receberDosOutrosJogadores(jogador, 10000);
                break;
            case 5:
                jogador.creditar(75000);
                break;
            case 6:
                jogador.creditar(30000);
                break;
            case 7:
                jogador.debitar(30000);
                break;
            case 8:
                pagarAosOutrosJogadores(jogador, 10000);
                break;
            case 9:
                PartidaService.recuarJogador(jogador, 1);
                break;
            case 10:
                PartidaService.recuarJogador(jogador, 3);
                break;
            case 11:
                jogador.debitar(40000);
                break;
            case 12:
                jogador.debitar(jogador.getPatrimonioTotal() * 0.05);
                break;
        }
    }

    private void avancarAteInicio(Jogador jogador) {
        Posicao posicao = jogador.getPosicaoAtual();

        do {
            posicao = posicao.getProxima();
            ITipoCasa casa = posicao.getDadoCasa();

            if (casa instanceof CasaEspecial especial
                    && "Inicio".equals(especial.getTipo())) {
                break;
            }
        } while (posicao != jogador.getPosicaoAtual());

        jogador.getPosicaoAtual().removerJogador(jogador);
        jogador.setPosicaoAtual(posicao);
        posicao.adicionarJogador(jogador);

        jogador.creditar(configs.ConfiguracoesPadrao.getPatrocinioInicial());
        IO.println("Você avançou até o Início e recebeu o patrocínio.");
    }

    private void receberDosOutrosJogadores(Jogador jogador, double valor) {
        for (Jogador outro : Tabuleiro.getJogadores()) {
            if (outro != jogador && !outro.isEliminado()) {
                outro.debitar(valor);
                jogador.creditar(valor);
            }
        }
    }

    private void pagarAosOutrosJogadores(Jogador jogador, double valor) {
        for (Jogador outro : Tabuleiro.getJogadores()) {
            if (outro != jogador && !outro.isEliminado()) {
                jogador.debitar(valor);
                outro.creditar(valor);
            }
        }
    }
}
