package configs;

public class ConfiguracoesPadrao {
    private static int numMaxJogadores = 6;
    private static int numMaxClubes = 40;
    private static int numMinJogadores = 2;
    private static int numMinClubes = 10;
    private static double patrimonioInicial = 1000000.0;
    private static double patrocinioInicial = 100000.0;
    private static double taxaDeMando = 0.1;
    private static int numRodadas = 60;
    private static int capacidadeHistorico = 10;
    private static long semente = 0L;


    public static int getNumMaxJogadores() {
        return numMaxJogadores;
    }

    public static void setNumMaxJogadores(int numMaxJogadores) {
        if (numMaxJogadores >= 2 && numMaxJogadores <= 6) {
            ConfiguracoesPadrao.numMaxJogadores = numMaxJogadores;
        }
    }

    public static int getNumMaxClubes() {
        return numMaxClubes;
    }

    public static void setNumMaxClubes(int numMaxClubes) {
        if (numMaxClubes >= 10 && numMaxClubes <= 40) {
            ConfiguracoesPadrao.numMaxClubes = numMaxClubes;
        }
    }

    public static int getNumMinJogadores() {
        return numMinJogadores;
    }

    public static int getNumMinClubes() {
        return numMinClubes;
    }

    public static double getTaxaDeMando() {
        return taxaDeMando;
    }

    public static int getNumRodadas() {
        return numRodadas;
    }

    public static void setNumRodadas(int numRodadas) {
        if (numRodadas > 0) {
            ConfiguracoesPadrao.numRodadas = numRodadas;
        }
    }

    public static int getCapacidadeHistorico() {
        return capacidadeHistorico;
    }

    public static void setCapacidadeHistorico(int capacidadeHistorico) {
        if (capacidadeHistorico > 0) {
            ConfiguracoesPadrao.capacidadeHistorico = capacidadeHistorico;
        }
    }

    public static long getSemente() {
        return semente;
    }

    public static void setSemente(long semente) {
        ConfiguracoesPadrao.semente = semente;
    }

    public static double getPatrimonioInicial() {
        return patrimonioInicial;
    }

    public static void setPatrimonioInicial(double patrimonioInicial) {
        if (patrimonioInicial > 0) {
            ConfiguracoesPadrao.patrimonioInicial = patrimonioInicial;
        }
    }

    public static double getPatrocinioInicial() {
        return patrocinioInicial;
    }

    public static void setPatrocinioInicial(double patrocinioInicial) {
        if (patrocinioInicial >= 0) {
            ConfiguracoesPadrao.patrocinioInicial = patrocinioInicial;
        }
    }

    public static void setTaxaDeMando(double taxaDeMando) {
        if (taxaDeMando >= 0) {
            ConfiguracoesPadrao.taxaDeMando = taxaDeMando;
        }
    }
}