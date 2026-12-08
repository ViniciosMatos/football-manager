package modelos;

import interfaces.ITipoCasa;

public class Clube implements ITipoCasa {
    private String nome;
    private double valorAquisicao;
    private double taxaMando;
    private double multiplicador;
    private Jogador dono;

    public Clube(String nome, double valorAquisicao, double taxaMando) {
        this.nome = nome;
        this.valorAquisicao = valorAquisicao;
        this.taxaMando = taxaMando;
        this.multiplicador = 1.0;
        this.dono = null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValorAquisicao() {
        return valorAquisicao;
    }

    public void setValorAquisicao(double valorAquisicao) {
        this.valorAquisicao = valorAquisicao;
    }

    public double getTaxaMando() {
        return taxaMando;
    }

    public void setTaxaMando(double taxaMando) {
        this.taxaMando = taxaMando;
    }

    public double getMultiplicador() {
        return multiplicador;
    }

    public void setMultiplicador(double multiplicador) {
        this.multiplicador = multiplicador;
    }

    public Jogador getDono() {
        return dono;
    }

    public void setDono(Jogador dono) {
        this.dono = dono;
    }

    public void aumentarMultiplicador() {
        if (multiplicador < 2.0) {
            multiplicador = Math.min(2.0, multiplicador + 0.1);
        }
    }

    public void resetarMultiplicador() {
        multiplicador = 0.1;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("modelos.Clube: " + nome);
    }
}
