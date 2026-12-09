package modelos;

import configs.ConfiguracoesPadrao;
import interfaces.ITipoCasa;

public class Posicao{
    private ITipoCasa dadoCasa;
    private Posicao anterior;
    private Posicao proxima;
    private Jogador[] jogadoresNaPosicao = new Jogador[ConfiguracoesPadrao.getNumJogadores()];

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
        return jogadoresNaPosicao;
    }

    public void setAnterior(Posicao anterior) {
        this.anterior = anterior;
    }

    public void setProxima(Posicao proxima) {
        this.proxima = proxima;
    }

    public void setJogadoresNaPosicao(Jogador[] jogadoresNaPosicao) {
        this.jogadoresNaPosicao = jogadoresNaPosicao;
    }
}
