package configs;

public class ConfiguracoesPadrao {
    private static int numJogadores = 4;
    private static double taxaDeMando = 0.1;
    private int numRodadas = 10;

    public static int getNumJogadores() {
        return numJogadores;
    }

    public static void setNumJogadores(int numJogadores) {
        ConfiguracoesPadrao.numJogadores = numJogadores;
    }

    public static double getTaxaDeMando() {
        return taxaDeMando;
    }

    public static void setTaxaDeMando(double taxaDeMando) {
        ConfiguracoesPadrao.taxaDeMando = taxaDeMando;
    }

    public int getNumRodadas() {
        return numRodadas;
    }

    public void setNumRodadas(int numRodadas) {
        this.numRodadas = numRodadas;
    }
}
