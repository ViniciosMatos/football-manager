package services;

import java.util.ArrayList;

import interfaces.ITipoCasa;
import modelos.Carta;
import modelos.CasaEspecial;
import modelos.Clube;
import modelos.Jogador;

public class EfeitoCasaService {

    public static String aplicarEfeitoCasa(Jogador jogador, ITipoCasa casa) {
        if (casa instanceof Clube clube) {
            return tratarClube(jogador, clube);
        }
        if (casa instanceof CasaEspecial especial) {
            return tratarCasaEspecial(jogador, especial);
        }
        return "Nenhum efeito aplicado.";
    }

    private static String tratarCasaEspecial(Jogador jogador,
                                            CasaEspecial especial) {
        switch (especial.getTipo()) {
            case "Inicio":
                String inicio = jogador.getNome() + " está na casa de início.";
                IO.println(inicio);
                return inicio;
            case "Sorte_azar":
                String sorte = jogador.getNome() + " caiu em Sorte/Azar.";
                IO.println(sorte);
                return sorte;
            case "Pagamento":
                if (jogador.possuiClubes()) {
                    double valor = PagamentoService.arredondar(
                            jogador.getValorTotalDeClubes() * 0.01);
                    jogador.debitar(valor);
                    String pagamento = "Pagou R$ " + valor
                            + " em folha salarial.";
                    IO.println(pagamento);
                    return pagamento;
                }
                String semClubesPagamento = "Não possui clubes; folha salarial não paga.";
                IO.println(semClubesPagamento);
                return semClubesPagamento;
            case "Premiação":
                if (jogador.possuiClubes()) {
                    double valor = PagamentoService.arredondar(
                            jogador.getValorTotalDeClubes() * 0.02);
                    jogador.creditar(valor);
                    String premiacao = "Recebeu R$ " + valor
                            + " de premiação por títulos.";
                    IO.println(premiacao);
                    return premiacao;
                }
                String semClubesPremiacao = "Não possui clubes; nenhuma premiação recebida.";
                IO.println(semClubesPremiacao);
                return semClubesPremiacao;
        }
        return "Nenhum efeito especial aplicado.";
    }

    public static String tratarClube(Jogador jogador, Clube clube) {
        if (clube.getDono() == null) {
            if (jogador.getSaldo() >= clube.getValorAquisicao()) {
                String resposta = IO.readln(clube.getNome()
                        + " disponível para compra.\nComprar? (s/n): ").trim();

                if (resposta.equalsIgnoreCase("s")) {
                    jogador.comprarClube(clube);
                    return "Comprou o clube " + clube.getNome() + ".";
                }

                String recusou = "Não comprou o clube " + clube.getNome() + "; "
                        + "o multiplicador foi atualizado.";
                IO.println(recusou);
                clube.aumentarMultiplicador();
                return recusou;
            }

            String semSaldo = "Saldo insuficiente para comprar "
                    + clube.getNome() + "; o multiplicador foi atualizado.";
            IO.println(semSaldo);
            clube.aumentarMultiplicador();
            return semSaldo;
        }

        if (clube.getDono() == jogador) {
            String proprio = "O clube " + clube.getNome()
                    + " já pertence a " + jogador.getNome() + ".";
            IO.println(proprio);
            return proprio;
        }

        double taxa = PagamentoService.arredondar(
                clube.getTaxaMando() * clube.getMultiplicador());
        double taxaRecebida = PagamentoService.pagarAoOutro(
                jogador, clube.getDono(), taxa);

        if (taxaRecebida > 0) {
            clube.getDono().adicionarTaxasRecebidas(taxaRecebida);
            clube.cobrarTaxa(taxaRecebida);
        }

        clube.aumentarMultiplicador();

        String taxaPaga = jogador.getNome() + " pagou R$ " + taxaRecebida
                + " de taxa de mando para " + clube.getDono().getNome() + ".";
        IO.println(taxaPaga);
        return taxaPaga;
    }

    public static String aplicarEfeitoCasa(Jogador jogador, ITipoCasa casa,
                                          Baralhoservice baralho,
                                          ArrayList<Jogador> jogadores) {
        if (casa instanceof CasaEspecial especial
                && "Sorte_azar".equals(especial.getTipo())) {
            Carta carta = baralho.tirarCarta();
            if (carta == null) {
                return "Não havia cartas disponíveis no baralho.";
            }

            baralho.executarEfeito(carta, jogador, jogadores);
            return "Retirou a carta " + carta.getId() + " do topo do baralho.";
        }

        return aplicarEfeitoCasa(jogador, casa);
    }

}