package modelos;

import configs.ConfiguracoesPadrao;
import interfaces.ITipoCasa;

public class Clube implements ITipoCasa {
    private String nome;
    private double valorAquisicao;
    private double taxaMando;
    private double multiplicador = 1.0;
    private Jogador dono = null;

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

    public double getTaxaMando() {
        return taxaMando;
    }

    public double getMultiplicador() {
        return multiplicador;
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
        multiplicador = 1;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println(nome);
    }
}
