package configs;

public class ConfiguracoesPadrao {
    private static int numMaxJogadores = 4;
    private static double patrimonioInicial = 1000000.0;
    private static double patrocinioInicial = 500000.0;
    private static double taxaDeMando = 0.1;
    private int numRodadas = 10;


    public static int getNumMaxJogadores() {
        return numMaxJogadores;
    }

    public static void setNumMaxJogadores(int numMaxJogadores) {
        ConfiguracoesPadrao.numMaxJogadores = numMaxJogadores;
    }

    public static double getTaxaDeMando() {
        return taxaDeMando;
    }

    public int getNumRodadas() {
        return numRodadas;
    }

    public void setNumRodadas(int numRodadas) {
        this.numRodadas = numRodadas;
    }

    public static double getPatrimonioInicial() {
        return patrimonioInicial;
    }

    public static void setPatrimonioInicial(double patrimonioInicial) {
        ConfiguracoesPadrao.patrimonioInicial = patrimonioInicial;
    }

    public static double getPatrocinioInicial() {
        return patrocinioInicial;
    }

    public static void setPatrocinioInicial(double patrocinioInicial) {
        ConfiguracoesPadrao.patrocinioInicial = patrocinioInicial;
    }

    public static void setTaxaDeMando(double taxaDeMando) {
        ConfiguracoesPadrao.taxaDeMando = taxaDeMando;
    }
}