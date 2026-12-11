package estrutura;

import configs.ConfiguracoesPadrao;
import interfaces.ITipoCasa;
import modelos.Jogador;

public class Posicao {
    private ITipoCasa dadoCasa;
    Posicao anterior;
    Posicao proxima;
    private Jogador[] jogadoresNaPosicao = new Jogador[ConfiguracoesPadrao.getNumMaxJogadores()];

    public Posicao(ITipoCasa dadoCasa) {
        this.dadoCasa = dadoCasa;
    }

    public ITipoCasa getDadoCasa() {
        return dadoCasa;
    }

    public Posicao getAnterior() {
        return anterior;
    }

    public Posicao getProxima() {
        return proxima;
    }

    public Jogador[] getJogadoresNaPosicao() {
        return jogadoresNaPosicao.clone();
    }

    public void adicionarJogador(Jogador jogador) {
        if (jogador == null) {
            throw new IllegalArgumentException("Jogador não pode ser nulo.");
        }
        for (Jogador value : jogadoresNaPosicao) {
            if (value != null && value.equals(jogador)) {
                return;
            }
        }

        for (int i = 0; i < jogadoresNaPosicao.length; i++) {
            if (jogadoresNaPosicao[i] == null) {
                jogadoresNaPosicao[i] = jogador;
                return;
            }
        }
    }

    public boolean removerJogador(Jogador jogador){
        for (int i = 0; i < jogadoresNaPosicao.length; i++) {
            if (jogadoresNaPosicao[i] != null && jogadoresNaPosicao[i].equals(jogador)) {
                jogadoresNaPosicao[i] = null;
                return true;
            }
        }
        return false;
    }
}



