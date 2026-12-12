package modelos;

import configs.ConfiguracoesPadrao;
import estrutura.Posicao;

import java.util.ArrayList;

public class Jogador {
    private String nome;
    private double saldo = ConfiguracoesPadrao.getPatrimonioInicial();
    private int temporadas;
    private int voltasPendentes;
    private double taxasRecebidas;
    private boolean eliminado;
    private Posicao posicaoAtual;
    private final ArrayList<Clube> clubes = new ArrayList<>();

    public Jogador(String nome, Posicao posicaoInicial) {
        this.nome = nome;
        this.posicaoAtual = posicaoInicial;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void creditar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public void debitar(double valor) {
        if (valor > 0) {
            services.PagamentoService.processarCobranca(this, null, valor);
        }
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void incrementarTemporadas() {
        temporadas++;
    }

    public void setTemporadas(int temporadas) {
        if (temporadas >= 0) {
            this.temporadas = temporadas;
        }
    }

    public int getVoltasPendentes() {
        return voltasPendentes;
    }

    public void adicionarVoltasPendentes() {
        voltasPendentes++;
    }

    public void decrementarVoltasPendentes() {
        if (voltasPendentes > 0) {
            voltasPendentes--;
        }
    }

    public double getTaxasRecebidas() {
        return taxasRecebidas;
    }

    public void adicionarTaxasRecebidas(double valor) {
        if (valor > 0) {
            taxasRecebidas += valor;
        }
    }

    public void setTaxasRecebidas(double taxasRecebidas) {
        if (taxasRecebidas >= 0) {
            this.taxasRecebidas = taxasRecebidas;
        }
    }

    public boolean isEliminado() {
        return eliminado;
    }

    public void setEliminado(boolean eliminado) {
        this.eliminado = eliminado;
    }

    public Posicao getPosicaoAtual() {
        return posicaoAtual;
    }

    public void setPosicaoAtual(Posicao posicaoAtual) {
        this.posicaoAtual = posicaoAtual;
    }

    public ArrayList<Clube> getClubes() {
        return clubes;
    }

    public boolean possuiClubes() {
        return !clubes.isEmpty();
    }

    public void adicionarClube(Clube clube) {
        if (clube != null && !clubes.contains(clube)) {
            clubes.add(clube);
            clube.setDono(this);
        }
    }

    public void removerClube(Clube clube) {
        if (clube != null && clubes.remove(clube)) {
            clube.setDono(null);
            clube.resetarMultiplicador();
        }
    }

    public void comprarClube(Clube clube) {
        if (clube == null || clube.getDono() != null) {
            return;
        }

        if (saldo >= clube.getValorAquisicao()) {
            saldo -= clube.getValorAquisicao();
            adicionarClube(clube);
            IO.println("Você comprou o clube " + clube.getNome() + "!");
        }
    }

    public double getValorTotalDeClubes() {
        double total = 0;

        for (Clube clube : clubes) {
            total += clube.getValorAquisicao();
        }

        return total;
    }

    public double getPatrimonioTotal() {
        return saldo + getValorTotalDeClubes();
    }
}
