package configs;

import modelos.Jogador;

public class JogadoresPreDefinidos {
    public static Jogador[] criarJogadoresPreDefinidos(){
        return new Jogador[]{
                new Jogador("Jogador 1", null),
                new Jogador("Jogador 2", null),
                new Jogador("Jogador 3", null),
                new Jogador("Jogador 4", null),
        };
    }
}
