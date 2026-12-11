package services;

import configs.ConfiguracoesPadrao;
import estrutura.Posicao;
import interfaces.ITipoCasa;
import modelos.CasaEspecial;
import modelos.Jogador;

public class PartidaService {

    public static void jogarTurno(Jogador jogadorAtual) {
        int dado1 = (int) (Math.random() * 6) + 1;
        int dado2 = (int) (Math.random() * 6) + 1;

        IO.println(jogadorAtual.getNome() + " lançou " + dado1 + " + " + dado2
                + " = " + (dado1 + dado2));

        avancarJogador(jogadorAtual, dado1 + dado2);

        ITipoCasa casa = jogadorAtual.getPosicaoAtual().getDadoCasa();
        IO.println("Casa final: " + jogadorAtual.getPosicaoAtual().getDadoCasa().getClass().getSimpleName());

        EfeitoCasaService.aplicarEfeitoCasa(jogadorAtual, casa);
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
}
