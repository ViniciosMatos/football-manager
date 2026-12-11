package modelos;

import configs.ConfiguracoesPadrao;
import estrutura.Posicao;

import java.util.ArrayList;

public class Jogador {
    private String nome;

    private double patrimonio = ConfiguracoesPadrao.getPatrimonioInicial();;

    private ArrayList<Clube> clubes;
    private Posicao posicaoAtual;

    public Jogador(String nome, Posicao posicaoInicial) {
        this.nome = nome;
        this.clubes = new ArrayList<>();
        this.posicaoAtual = posicaoInicial;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Posicao getPosicaoAtual() {
        return posicaoAtual;
    }

    public void setPosicaoAtual(Posicao posicaoAtual) {
        this.posicaoAtual = posicaoAtual;
    }

    public double getPatrimonio() {
        return patrimonio;
    }



    public void adicionarClube(Clube clube) {
        clubes.add(clube);
    }
}
