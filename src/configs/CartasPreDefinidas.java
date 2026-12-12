package configs;

import modelos.Carta;

public class CartasPreDefinidas {
    public static Carta[] criarCartasPreDefinidas() {
        return new Carta[]{
                new Carta(1, true, "Receba R$ 50.000 do banco por nova negociação de patrocínio"),
                new Carta(2, true, "Avance 3 casas após uma vitória importante"),
                new Carta(3, true, "Avance até o Início e receba o patrocínio"),
                new Carta(4, true, "Todos os outros jogadores não eliminados pagam R$ 10.000 a você"),
                new Carta(5, true, "Receba R$ 75.000 de bônus por conquistar um título"),
                new Carta(6, true, "Receba R$ 30.000 por direitos de transmissão"),
                new Carta(7, false, "Pague R$ 30.000 ao banco por multa da federação"),
                new Carta(8, false, "Pague R$ 10.000 a cada um dos outros jogadores não eliminados"),
                new Carta(9, false, "Perdeu um jogador lesionado por 3 partidas! Volte uma casa"),
                new Carta(10, false, "Volte 3 casas após uma derrota inesperada"),
                new Carta(11, false, "Pague R$ 40.000 por uma contratação malsucedida"),
                new Carta(12, false, "Perca 5% do seu patrimônio por problemas financeiros"),
        };
    }
}








