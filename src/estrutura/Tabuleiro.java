package estrutura;

import interfaces.ITipoCasa;

public class Tabuleiro{
    private Posicao inicio;
    private int numClubes;
    private int numEspeciais;
    private int totalCasas;

    public Tabuleiro(int numClubes, int numEspeciais) {
        this.numClubes = numClubes;
        this.numEspeciais = numEspeciais;
        this.totalCasas = numClubes + numEspeciais;
        this.inicio = null;
    }

    public void adicionar(ITipoCasa objetoCasa){
        if (inicio == null){
            Posicao novaPosicao = new Posicao(objetoCasa);
            inicio = novaPosicao;
            inicio.proxima = inicio;
            inicio.anterior = inicio;
            return;
        }

        Posicao atual = inicio;
        while (atual.proxima != inicio) {
            atual = atual.proxima;
        }
        Posicao novaPosicao = new Posicao(objetoCasa);
        atual.proxima = novaPosicao;
        novaPosicao.anterior = atual;
        novaPosicao.proxima = inicio;
        inicio.anterior = novaPosicao;
    }

    public void exibirTabuleiro() {
        Posicao atual = inicio;
        do {
            atual.dadoCasa.exibirDetalhes();
            System.out.println("--------------------");
            atual = atual.proxima;
        } while (atual != inicio);
    }

    public int getTamanho() {
        return totalCasas;
    }
}
