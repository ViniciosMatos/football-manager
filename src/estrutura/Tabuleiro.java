package estrutura;

import configs.ConfiguracoesPadrao;
import interfaces.ITipoCasa;
import modelos.CasaEspecial;
import modelos.Clube;
import modelos.Jogador;

public class Tabuleiro {
    private Posicao inicio;

    private Jogador[] jogadores = new Jogador[ConfiguracoesPadrao.getNumMaxJogadores()];

    private Jogador jogadorAtual = jogadores[0];
    private int totalCasas;
    private CasaEspecial[] especiais = new CasaEspecial[]{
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

    public void adicionarJogador(Jogador novaJogador) {
        for (Jogador jogador :
                jogadores) {
            if (jogador != null && jogador.getNome().equals(novaJogador.getNome())) {
                IO.println("Jogador com o mesmo nome já existe. Por favor, escolha outro nome.");
                return;
            }
        }

        for (int i = 0; i < jogadores.length; i++) {
            if (jogadores[i] == null) {
                jogadores[i] = novaJogador;
                novaJogador.setPosicaoAtual(inicio);
                inicio.adicionarJogador(novaJogador);
                return;
            }
            IO.println("Não é possível adicionar mais jogadores. O limite máximo de jogadores foi atingido.");
        }
    }

    public void removerJogador(String nomeJogador) {
        for (int i = 0; i < jogadores.length; i++) {
            if (jogadores[i] != null && jogadores[i].getNome().equals(nomeJogador)) {
                jogadores[i] = null;
                return;
            }
        }
        IO.println("Jogador não encontrado no tabuleiro.");
    }

    public void editarJogador(int index, String novoNome) {
        if (index < 0 || index >= jogadores.length || jogadores[index] == null) {
            IO.println("Índice inválido ou jogador não encontrado.");
            return;
        }

        for (Jogador jogador : jogadores) {
            if (jogador != null && jogador.getNome().equals(novoNome)) {
                IO.println("Já existe um jogador com esse nome. Por favor, escolha outro nome.");
                return;
            }
        }

        jogadores[index].setNome(novoNome);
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

    public Jogador[] getJogadores() {
        return jogadores.clone();
    }

    public void exibirTabuleiro() {
        if (inicio == null) {
            System.out.println("O tabuleiro está vazio.");
            return;
        }

        Posicao atual = inicio;
        do {
            atual.getDadoCasa().exibirDetalhes();
            for (int i = 0; i < atual.getJogadoresNaPosicao().length; i++) {
                if (atual.getJogadoresNaPosicao()[i] != null) {
                    System.out.println(atual.getJogadoresNaPosicao()[i].getNome() + " | ");
                }
            }
            System.out.println("--------------------");
            atual = atual.getProxima();

        } while (atual != inicio);
    }

    public void avancarJogador(Jogador jogador, int casas) {
        Posicao posicaoAtual = jogador.getPosicaoAtual();
        for (int i = 0; i < casas; i++) {
            posicaoAtual = posicaoAtual.getProxima();
        }
        jogador.setPosicaoAtual(posicaoAtual);
    }
}
