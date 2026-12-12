package estrutura;

import configs.ConfiguracoesPadrao;
import interfaces.ITipoCasa;
import modelos.CasaEspecial;
import modelos.Clube;
import modelos.Jogador;

import java.util.ArrayList;

public class Tabuleiro {
    private Posicao inicio;

    private final ArrayList<Jogador> jogadores = new ArrayList<>();
    private int totalCasas;
    private CasaEspecial[] especiais = new CasaEspecial[]{
            new CasaEspecial("Inicio", "Você começou o jogo!"),
            new CasaEspecial("Sorte_azar", "Tire uma carta do baralho"),
            new CasaEspecial("Pagamento", "Pague o salário dos jogadores"),
            new CasaEspecial("Premiação", "Receba uma premiação por títulos conquistados")
    };

    public void criarTabuleiro(Clube[] clubes) {
        inicio = null;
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

    public void adicionarJogador(Jogador novoJogador) {
        if (jogadores.size() >= ConfiguracoesPadrao.getNumMaxJogadores()) {
            IO.println("Limite máximo de jogadores atingido.");
            return;
        }

        for (Jogador jogador : jogadores) {
            if (jogador.getNome().equalsIgnoreCase(novoJogador.getNome())) {
                IO.println("Já existe um jogador com esse nome.");
                return;
            }
        }

        jogadores.add(novoJogador);
        novoJogador.setPosicaoAtual(inicio);
        inicio.adicionarJogador(novoJogador);
    }

    public void removerJogador(String nomeJogador) {
        for (Jogador jogador : new ArrayList<>(jogadores)) {
            if (jogador.getNome().equalsIgnoreCase(nomeJogador)) {
                jogador.getPosicaoAtual().removerJogador(jogador);
                jogadores.remove(jogador);
                return;
            }
        }
        IO.println("Jogador não encontrado no tabuleiro.");
    }

    public void editarJogador(int index, String novoNome) {
        if (index < 0 || index >= jogadores.size() || jogadores.get(index) == null) {
            IO.println("Índice inválido ou jogador não encontrado.");
            return;
        }

        for (Jogador jogador : jogadores) {
            if (jogador != null
                    && jogador.getNome().equalsIgnoreCase(novoNome)) {
                IO.println("Já existe um jogador com esse nome. Por favor, escolha outro nome.");
                return;
            }
        }

        jogadores.get(index).setNome(novoNome);
    }

    public void adicionar(ITipoCasa objetoCasa) {
        if (inicio == null) {
            inicio = new Posicao(objetoCasa);
            inicio.proxima = inicio;
            inicio.anterior = inicio;
            return;
        }

        Posicao atual = inicio;
        while (atual.getProxima() != inicio) {
            atual = atual.getProxima();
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

    public ArrayList<Jogador> getJogadores() {
        return new ArrayList<>(jogadores);
    }

    public void exibirTabuleiro() {
        if (inicio == null) {
            System.out.println("O tabuleiro está vazio.");
            return;
        }

        Posicao atual = inicio;
        do {
            atual.getDadoCasa().exibirDetalhes();
            for (Jogador jogador : atual.getJogadoresNaPosicao()) {
                if (jogador != null) {
                    System.out.println(jogador.getNome() + " | ");
                }
            }
            System.out.println("--------------------");
            atual = atual.getProxima();

        } while (atual != inicio);
    }



    public void recuarJogador(Jogador jogador, int casas) {
        Posicao atual = jogador.getPosicaoAtual();
        atual.removerJogador(jogador);

        for (int i = 0; i < casas; i++) {
            atual = atual.getAnterior();
        }

        jogador.setPosicaoAtual(atual);
        atual.adicionarJogador(jogador);
    }

}
