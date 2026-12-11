package modelos;

import configs.ConfiguracoesPadrao;
import estrutura.Posicao;

import java.util.ArrayList;

public class Jogador {
    private String nome;
    private double saldo = ConfiguracoesPadrao.getPatrimonioInicial();;
    private int temporadas = 0;
    private int voltasPendentes = 0;
    private double taxasRecebidas = 0;
    private boolean eliminado = false;
    private Posicao posicaoAtual;
    private ArrayList<Clube> clubes = new ArrayList<>();;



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

    public Posicao getPosicaoAtual() {
        return posicaoAtual;
    }

    public void setPosicaoAtual(Posicao posicaoAtual) {
        this.posicaoAtual = posicaoAtual;
    }

    public double getSaldo() {
        return saldo;
    }

    public void creditar(double valor){
        saldo += valor;
    }

    public void debitar(double valor) {
        if (valor < 0) return;
        saldo -= valor;

        if (saldo >= 0) return;

        double valorDevido = -saldo;
        saldo = 0;

        venderClube(valorDevido);
        if (valorDevido > 0) {
            eliminado = true;
            IO.println("Jogador " + nome
                    + " foi eliminado por não conseguir pagar a dívida.");
        }
    }

    public void venderClube(double valorDevido){
        while (valorDevido > 0 && possuiClubes()) {
            IO.println("---- CLUBES DISPONÍVEIS PARA VENDA ----");

            for (int i = 0; i < clubes.size(); i++) {
                Clube clube = clubes.get(i);
                double valorVenda = clube.getValorAquisicao() / 2;

                IO.println(i + " - " + clube.getNome()
                        + " | Valor de venda: " + valorVenda);
            }

            try {
                int indice = Integer.parseInt(
                        IO.readln("Digite o índice do clube para vender:")
                );

                if (indice < 0 || indice >= clubes.size()) {
                    IO.println("Índice inválido.");
                    continue;
                }

                Clube clube = clubes.get(indice);
                double valorVenda = clube.getValorAquisicao() / 2;

                removerClube(clube);
                valorDevido -= valorVenda;

            } catch (NumberFormatException e) {
                IO.println("Entrada inválida.");
            }

            if (possuiClubes()) {
                IO.println("Dívida restante: " + valorDevido);
            }
        }
    }

    public void removerClube(Clube clube){
        if (clubes.contains(clube)){
            clube.setDono(null);
            clube.resetarMultiplicador();
            creditar(clube.getValorAquisicao() / 2);
            clubes.remove(clube);
        }
    }

    public boolean isEliminado() {
        return eliminado;
    }

    public boolean possuiClubes(){
        return !clubes.isEmpty();
    }

    public double getPatrimonioTotal() {
        double total = saldo;
        for (Clube clube : clubes) {
            total += clube.getValorAquisicao();
        }
        return total;
    }

    public double getValorTotalDeClubes() {
        double total = 0;
        for (Clube clube : clubes) {
            total += clube.getValorAquisicao();
        }
        return total;
    }


    public void adicionarClube(Clube clube) {
        clubes.add(clube);
    }

    public int getTemporadas() {
        return temporadas;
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

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public void setTaxasRecebidas(double taxasRecebidas) {
        this.taxasRecebidas = taxasRecebidas;
    }

    public void setEliminado(boolean eliminado) {
        this.eliminado = eliminado;
    }

    public void setClubes(ArrayList<Clube> clubes) {
        this.clubes = clubes;
    }

    public double getTaxasRecebidas() {
        return taxasRecebidas;
    }

    public ArrayList<Clube> getClubes() {
        return clubes;
    }
}
