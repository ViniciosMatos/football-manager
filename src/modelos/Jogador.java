package modelos;

import java.util.ArrayList;

public class Jogador<T> {
    private String nome;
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

    public Posicao getPosicaoAtual() {
        return posicaoAtual;
    }

    public void adicionarClube(Clube clube) {
        clubes.add(clube);
    }
}
