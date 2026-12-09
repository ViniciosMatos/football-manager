package estrutura;

import interfaces.ITipoCasa;
import modelos.CasaEspecial;
import modelos.Clube;
import modelos.Posicao;

public class Tabuleiro{
    Posicao inicio;
    private int totalCasas;
    CasaEspecial[] especiais = new CasaEspecial[]{
            new CasaEspecial("Inicio", "Você começou o jogo!"),
            new CasaEspecial("Sorte_azar", "Tire uma carta do baralho"),
            new CasaEspecial("Pagamento", "Pague o salário dos jogadores"),
            new CasaEspecial("Premiação", "Receba uma premiação por títulos conquistados")
    };

    public void criarTabuleiro(Clube[] clubes) {
        totalCasas = clubes.length + especiais.length;
        ITipoCasa[] casas = new ITipoCasa[totalCasas];

        for (int k = 0; k < especiais.length; k++) {
            int posicao = Math.round(k * (float) totalCasas / especiais.length);
            casas[posicao] = especiais[k];
        }

        int indiceClube = 0;
        for (int i = 0; i < casas.length; i++) {
            if (casas[i] == null) {
                casas[i] = clubes[indiceClube];
                indiceClube++;
            }
        }

        inicio = null;
        for (ITipoCasa casa : casas) {
            adicionar(casa);
        }

    }

    public void adicionar(ITipoCasa objetoCasa){
        if (inicio == null){
            inicio = new Posicao(objetoCasa);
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

    public Posicao getInicio() {
        return inicio;
    }

    public int getTamanho() {
        return totalCasas;
    }

    public void exibirTabuleiro() {
        if (inicio == null) {
            System.out.println("O tabuleiro está vazio.");
            return;
        }

        Posicao atual = inicio;
        do {
            atual.dadoCasa.exibirDetalhes();
            System.out.println("--------------------");
            atual = atual.proxima;
        } while (atual != inicio);
    }
}
