package estrutura;

import modelos.RegistroTurno;

public class FilaHistorico {
    private static class No {
        RegistroTurno registro;
        No proximo;

        No(RegistroTurno registro) {
            this.registro = registro;
        }
    }

    private final int capacidade;
    private No inicio;
    private No fim;
    private int tamanho;

    public FilaHistorico(int capacidade) {
        this.capacidade = capacidade > 0 ? capacidade : 10;
    }

    public void adicionar(RegistroTurno registro) {
        No novo = new No(registro);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }

        tamanho++;

        if (tamanho > capacidade) {
            inicio = inicio.proximo;
            tamanho--;
        }
    }

    public int getTamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public void exibir() {
        if (estaVazia()) {
            IO.println("O histórico está vazio.");
            return;
        }

        IO.println("--- Histórico das últimas rodadas ---");
        No atual = inicio;

        while (atual != null) {
            RegistroTurno registro = atual.registro;
            IO.println("Rodada " + registro.getRodada()
                    + " | " + registro.getNomeJogador()
                    + " | Dados: " + registro.getDado1()
                    + " + " + registro.getDado2()
                    + " | Destino: " + registro.getCasaDestino()
                    + " | Efeito: " + registro.getEfeito()
                    + " | Saldo: R$ " + registro.getSaldoAntes()
                    + " -> R$ " + registro.getSaldoDepois());
            atual = atual.proximo;
        }
    }
}
