package modelos;

public class ResultadoTurno {
    private final int dado1;
    private final int dado2;
    private final String casaDestino;
    private final String efeito;

    public ResultadoTurno(int dado1, int dado2, String casaDestino, String efeito) {
        this.dado1 = dado1;
        this.dado2 = dado2;
        this.casaDestino = casaDestino;
        this.efeito = efeito;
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
}
