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
    private final ArrayList<Clube> clubes = new ArrayList<>();
    private int totalCasas;
    private CasaEspecial[] especiais = new CasaEspecial[]{
            new CasaEspecial("Inicio", "Você começou o jogo!"),
            new CasaEspecial("Sorte_azar", "Tire uma carta do baralho"),
            new CasaEspecial("Pagamento", "Pague o salário dos jogadores"),
            new CasaEspecial("Premiação", "Receba uma premiação por títulos conquistados")
    };

    public void criarTabuleiro(Clube[] clubesNovos) {
        inicio = null;
        clubes.clear();

        for (Clube clube : clubesNovos) {
            clubes.add(clube);
        }

        totalCasas = clubes.size() + especiais.length;
        ITipoCasa[] casas = new ITipoCasa[totalCasas];

        for (int k = 0; k < especiais.length; k++) {
            int posicao = Math.round(k * (float) totalCasas / especiais.length);
            casas[posicao] = especiais[k];
        }

        int indiceClube = 0;
        for (int i = 0; i < casas.length; i++) {
            if (casas[i] == null) {
                casas[i] = clubes.get(indiceClube);
                indiceClube++;
            }
        }

        for (ITipoCasa casa : casas) {
            adicionar(casa);
        }
    }

    public boolean adicionarJogador(Jogador novoJogador) {
        if (novoJogador == null || novoJogador.getNome().trim().isEmpty()) {
            IO.println("Nome do jogador não pode ser vazio.");
            return false;
        }

        if (jogadores.size() >= ConfiguracoesPadrao.getNumMaxJogadores()) {
            IO.println("Limite máximo de jogadores atingido.");
            return false;
        }

        for (Jogador jogador : jogadores) {
            if (jogador.getNome().equalsIgnoreCase(novoJogador.getNome().trim())) {
                IO.println("Já existe um jogador com esse nome.");
                return false;
            }
        }

        if (inicio == null) {
            IO.println("Crie o tabuleiro com os clubes antes de adicionar jogadores.");
            return false;
        }

        jogadores.add(novoJogador);
        novoJogador.setPosicaoAtual(inicio);
        inicio.adicionarJogador(novoJogador);
        IO.println("Jogador " + novoJogador.getNome() + " criado com sucesso.");
        return true;
    }

    public boolean removerJogador(String nomeJogador) {
        for (Jogador jogador : new ArrayList<>(jogadores)) {
            if (jogador.getNome().equalsIgnoreCase(nomeJogador)) {
                jogador.getPosicaoAtual().removerJogador(jogador);
                jogadores.remove(jogador);
                IO.println("Jogador " + jogador.getNome() + " removido com sucesso.");
                return true;
            }
        }
        IO.println("Jogador não encontrado no tabuleiro.");
        return false;
    }

    public void editarJogador(int index, String novoNome) {
        if (novoNome == null || novoNome.trim().isEmpty()) {
            IO.println("Nome não pode ser vazio.");
            return;
        }

        if (index < 0 || index >= jogadores.size()) {
            IO.println("Índice inválido ou jogador não encontrado.");
            return;
        }

        for (int i = 0; i < jogadores.size(); i++) {
            if (i != index
                    && jogadores.get(i).getNome().equalsIgnoreCase(novoNome.trim())) {
                IO.println("Já existe um jogador com esse nome.");
                return;
            }
        }

        jogadores.get(index).setNome(novoNome.trim());
        IO.println("Jogador editado com sucesso.");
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

    public ArrayList<Clube> getClubes() {
        return new ArrayList<>(clubes);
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

    public boolean temClubes() {
        if (inicio == null) {
            return false;
        }

        Posicao atual = inicio;
        do {
            if (atual.getDadoCasa() instanceof Clube) {
                return true;
            }
            atual = atual.getProxima();
        } while (atual != inicio);

        return false;
    }

    public boolean adicionarClube(Clube novoClube) {
        if (clubes.size() >= ConfiguracoesPadrao.getNumMaxClubes()) {
            IO.println("Limite máximo de clubes atingido.");
            return false;
        }

        for (Clube clube : clubes) {
            if (clube.getNome().equalsIgnoreCase(novoClube.getNome())) {
                IO.println("Já existe um clube com esse nome.");
                return false;
            }
        }

        clubes.add(novoClube);
        Clube[] atualizados = clubes.toArray(new Clube[0]);
        criarTabuleiro(atualizados);
        return true;
    }

    public void editarClube(int index, String novoNome,
                            double novoValor, double novaTaxa) {
        if (index < 0 || index >= clubes.size()) {
            IO.println("Índice inválido.");
            return;
        }

        for (int i = 0; i < clubes.size(); i++) {
            if (i != index
                    && clubes.get(i).getNome().equalsIgnoreCase(novoNome)) {
                IO.println("Já existe um clube com esse nome.");
                return;
            }
        }

        Clube clube = clubes.get(index);
        clube.setNome(novoNome);
        clube.setValorAquisicao(novoValor);
        clube.setTaxaMando(novaTaxa);
        criarTabuleiro(clubes.toArray(new Clube[0]));
    }

    public boolean removerClube(int index) {
        if (clubes.size() <= ConfiguracoesPadrao.getNumMinClubes()) {
            IO.println("Não é permitido ficar abaixo de 10 clubes.");
            return false;
        }

        if (index < 0 || index >= clubes.size()) {
            IO.println("Índice inválido.");
            return false;
        }

        Clube removido = clubes.remove(index);
        if (removido.getDono() != null) {
            removido.getDono().removerClube(removido);
        }

        criarTabuleiro(clubes.toArray(new Clube[0]));
        return true;
    }

    public void atualizarSaldoInicialDosJogadores(double novoSaldo) {
        for (Jogador jogador : jogadores) {
            jogador.setSaldo(novoSaldo);
        }
    }

}
