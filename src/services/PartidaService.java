package services;

import configs.ConfiguracoesPadrao;
import estrutura.Posicao;
import interfaces.ITipoCasa;
import modelos.CasaEspecial;
import modelos.Clube;
import modelos.Jogador;
import modelos.ResultadoTurno;

import java.util.ArrayList;
import java.util.Random;

public class PartidaService {
    private static Random random = new Random(ConfiguracoesPadrao.getSemente());

    public static void configurarSemente(long semente) {
        random = new Random(semente);
    }

    public static ResultadoTurno jogarTurno(Jogador jogadorAtual) {
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;

        IO.println(jogadorAtual.getNome() + " lançou " + dado1 + " + " + dado2
                + " = " + (dado1 + dado2));

        avancarJogador(jogadorAtual, dado1 + dado2);

        ITipoCasa casa = jogadorAtual.getPosicaoAtual().getDadoCasa();
        String casaDestino;

        if (casa instanceof Clube clube) {
            casaDestino = "Clube: " + clube.getNome();
        } else if (casa instanceof CasaEspecial especial) {
            casaDestino = "Casa especial: " + especial.getTipo();
        } else {
            casaDestino = "Casa desconhecida";
        }

        IO.println("Casa final: " + casaDestino);
        String efeito = EfeitoCasaService.aplicarEfeitoCasa(jogadorAtual, casa);

        return new ResultadoTurno(dado1, dado2, casaDestino, efeito);
    }

    public static ResultadoTurno jogarTurno(Jogador jogadorAtual,
                                            Baralhoservice baralho,
                                            ArrayList<Jogador> jogadores) {
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;

        IO.println(jogadorAtual.getNome() + " lançou " + dado1 + " + " + dado2
                + " = " + (dado1 + dado2));

        avancarJogador(jogadorAtual, dado1 + dado2);

        ITipoCasa casa = jogadorAtual.getPosicaoAtual().getDadoCasa();
        String casaDestino;

        if (casa instanceof Clube clube) {
            casaDestino = "Clube: " + clube.getNome();
        } else if (casa instanceof CasaEspecial especial) {
            casaDestino = "Casa especial: " + especial.getTipo();
        } else {
            casaDestino = "Casa desconhecida";
        }

        IO.println("Casa final: " + casaDestino);
        String efeito = EfeitoCasaService.aplicarEfeitoCasa(
                jogadorAtual, casa, baralho, jogadores);

        return new ResultadoTurno(dado1, dado2, casaDestino, efeito);
    }

    public static void avancarJogador(Jogador jogador, int casas) {
        Posicao posicaoAtual = jogador.getPosicaoAtual();
        posicaoAtual.removerJogador(jogador);
        for (int i = 0; i < casas; i++) {
            posicaoAtual = posicaoAtual.getProxima();
            if (posicaoAtual.getDadoCasa() instanceof CasaEspecial especial) {
                if (especial.getTipo().equals("Inicio")) {
                    if (jogador.getVoltasPendentes() > 0) {
                        jogador.decrementarVoltasPendentes();
                        IO.println("Reposição de volta; não recebeu patrocínio.");
                    } else {
                        jogador.incrementarTemporadas();
                        jogador.creditar(ConfiguracoesPadrao.getPatrocinioInicial());
                        IO.println("Você passou pelo início e recebeu patrocínio.");
                    }
                }
            }
        }
        jogador.setPosicaoAtual(posicaoAtual);
        posicaoAtual.adicionarJogador(jogador);
    }

    public static void recuarJogador(Jogador jogador, int casas) {
        Posicao posicaoAtual = jogador.getPosicaoAtual();
        posicaoAtual.removerJogador(jogador);
        for (int i = 0; i < casas; i++) {
            posicaoAtual = posicaoAtual.getAnterior();
            if (posicaoAtual.getDadoCasa() instanceof CasaEspecial especial){
                if (especial.getTipo().equals("Inicio")){
                    jogador.adicionarVoltasPendentes();
                }
            }
        }
        jogador.setPosicaoAtual(posicaoAtual);
        posicaoAtual.adicionarJogador(jogador);
    }

    public void cobrarTaxaDeMando(Jogador jogador, Clube clube){
        if (clube.getDono() != null && clube.getDono() != jogador){
            double taxa = clube.getTaxaMando() * clube.getMultiplicador();
            clube.aumentarMultiplicador();

            PagamentoService.pagarAoOutro(jogador, clube.getDono(), taxa);
        }
    }
}
