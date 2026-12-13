package modelos;

public class RegistroTurno {
    private final int rodada;
    private final String nomeJogador;
    private final int dado1;
    private final int dado2;
    private final String casaDestino;
    private final String efeito;
    private final double saldoAntes;
    private final double saldoDepois;

    public RegistroTurno(int rodada, String nomeJogador, int dado1, int dado2,
                         String casaDestino, String efeito,
                         double saldoAntes, double saldoDepois) {
        this.rodada = rodada;
        this.nomeJogador = nomeJogador;
        this.dado1 = dado1;
        this.dado2 = dado2;
        this.casaDestino = casaDestino;
        this.efeito = efeito;
        this.saldoAntes = saldoAntes;
        this.saldoDepois = saldoDepois;
    }

    public int getRodada() {
        return rodada;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public int getDado1() {
        return dado1;
    }

    public int getDado2() {
        return dado2;
    }

    public String getCasaDestino() {
        return casaDestino;
    }

    public String getEfeito() {
        return efeito;
    }

    public double getSaldoAntes() {
        return saldoAntes;
    }

    public double getSaldoDepois() {
        return saldoDepois;
    }
}

