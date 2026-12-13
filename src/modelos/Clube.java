package modelos;

import configs.ConfiguracoesPadrao;
import interfaces.ITipoCasa;

public class Clube implements ITipoCasa {
    private String nome;
    private double valorAquisicao;
    private double taxaMando;
    private double multiplicador = 1.0;
    private Jogador dono = null;
    private double totalTaxaCobrada = 0.0;

    public Clube(String nome, double valorAquisicao) {
        this.nome = nome;
        this.valorAquisicao = valorAquisicao;
        this.taxaMando = valorAquisicao * ConfiguracoesPadrao.getTaxaDeMando();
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
        if (valorAquisicao > 0) {
            this.valorAquisicao = valorAquisicao;
            this.taxaMando = valorAquisicao * ConfiguracoesPadrao.getTaxaDeMando();
        }
    }
    public double getTaxaMando() {
        return taxaMando;
    }
    public void setTaxaMando(double taxaMando) {
        if (taxaMando >= 0) {
            this.taxaMando = taxaMando;
        }
    }
    public double getMultiplicador() {
        return multiplicador;
    }
    public void aumentarMultiplicador() {
        if (multiplicador < 2.0) {
            multiplicador = Math.min(2.0, multiplicador + 0.1);
        }
    }
    public void resetarMultiplicador() {
        multiplicador = 1;
    }
    public Jogador getDono() {
        return dono;
    }
    public void setDono(Jogador dono) {
        this.dono = dono;
    }
    public double getTotalTaxaCobrada() {
        return totalTaxaCobrada;
    }
    public void cobrarTaxa(double valor) {
        if (valor > 0) {
            totalTaxaCobrada += valor;
        }
    }
    @Override
    public void exibirDetalhes() {
        System.out.println(nome);
    }
}
