package configs;

import modelos.Clube;

public class ClubesPreDefinidos {
    public static Clube[] obterClubesPadrao() {
        return new Clube[] {
                new Clube("Santos", 200000),
                new Clube("Bahia", 280000),
                new Clube("Fortaleza", 310000),
                new Clube("Vasco da Gama", 350000),
                new Clube("Fluminense", 400000),
                new Clube("Botafogo", 450000),
                new Clube("Cruzeiro", 500000),
                new Clube("Atlético Mineiro", 550000),
                new Clube("Grêmio", 600000),
                new Clube("Internacional", 650000),
                new Clube("Corinthians", 850000),
                new Clube("São Paulo", 900000),
                new Clube("Palmeiras", 950000),
                new Clube("Flamengo", 1000000)
        };
    }
}
