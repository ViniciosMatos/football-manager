package modelos;

import interfaces.ITipoCasa;

public class CasaEspecial implements ITipoCasa {
    private String tipo;
    private String efeito;

    public CasaEspecial(String tipo, String efeito) {
        this.tipo = tipo;
        this.efeito = efeito;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Casa Especial: " + tipo);
        System.out.println("Efeito: " + efeito);
    }
}
