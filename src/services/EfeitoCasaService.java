package services;

import interfaces.ITipoCasa;
import modelos.CasaEspecial;
import modelos.Clube;
import modelos.Jogador;

public class EfeitoCasaService {

    public static void aplicarEfeitoCasa(Jogador jogador, ITipoCasa casa) {
        if (casa instanceof Clube clube) {
            tratarClube(jogador, clube);
        }
        if (casa instanceof CasaEspecial especial) {
            tratarCasaEspecial(jogador, especial);
        }
    }

    private static void tratarCasaEspecial(Jogador jogador,
                                           CasaEspecial especial) {
        IO.println("Casa especial: " + especial.getTipo());

        switch (especial.getTipo()) {
            case "Inicio":
                IO.println(jogador.getNome() + " está na casa de início.");
                break;
            case "Sorte_azar":
                IO.println(jogador.getNome() + " caiu em Sorte/Azar.");
                break;
            case "Pagamento":
                if (jogador.possuiClubes()){
                    jogador.debitar(jogador.getValorTotalDeClubes() * 0.01);
                    IO.println("Você pagou 1% do valor total dos clubes que possui.");
                    break;
                }
                IO.println("Você não possui clubes para pagar a taxa.");
                break;
            case "Premiação":
                if (jogador.possuiClubes()){
                    jogador.creditar(jogador.getValorTotalDeClubes() * 0.02);
                    IO.println("Você recebeu 2% do valor total dos clubes que possui.");
                    break;
                }
                IO.println("Você não possui clubes para receber a premiação.");
                break;
        }
    }

    public static void tratarClube(Jogador jogador, Clube clube) {
        if (clube.getDono() == null) {
            if (jogador.getSaldo() >= clube.getValorAquisicao()) {
                String comprar = IO.readln(clube.getNome() + " disponível para compra.\nVocê deseja comprar? (s/n) ");
                if (comprar.equals("s")) {
                    jogador.comprarClube(clube);
                } else {
                    IO.println("Você optou por não comprar o clube " + clube.getNome() + ".");
                    clube.aumentarMultiplicador();
                }
            } else {
                IO.println("Saldo insuficiente para comprar " + clube.getNome() + ".");
                clube.aumentarMultiplicador();

            }
        } else if (clube.getDono() != jogador) {
            double taxa = clube.getTaxaMando()
                    * clube.getMultiplicador();

            PagamentoService.pagarAoOutro(jogador, clube.getDono(), taxa);
            clube.getDono().adicionarTaxasRecebidas(taxa);
            clube.aumentarMultiplicador();

        }
    }
}