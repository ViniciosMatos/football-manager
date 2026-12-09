package estrutura;

import configs.ClubesPreDefinidos;
import modelos.Clube;


public class Menu {
    public static void exibirMenu() {
        boolean menu = true;

        Tabuleiro tabuleiro = new Tabuleiro();
        while (menu) {

            System.out.println("=== Menu ===");
            System.out.println("1. Usar campeonato pré-definido");
            System.out.println("2. Criar campeonato personalizado");
            System.out.println("3. Exibir Tabuleiro");
            System.out.println("4. Sair");

            try {
                int opcao = Integer.parseInt(IO.readln());

                switch (opcao) {
                    case 1:
                        tabuleiro = campeonatoPreDefinido(tabuleiro);
                        break;
                    case 2:
                        tabuleiro = campeonatoPersonalizado(tabuleiro);
                        break;
                    case 3:
                        exibirTabuleiro(tabuleiro);
                        break;
                    case 4:
                        System.out.println("Saindo do programa...");
                        menu = false;
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, insira um número.");
            }
        }
    }

    public static Tabuleiro campeonatoPreDefinido(Tabuleiro tabuleiro) {
        System.out.println("Campeonato pré-definido selecionado.");
        tabuleiro.criarTabuleiro(ClubesPreDefinidos.obterClubesPadrao());
        return tabuleiro;
    }

    public static Tabuleiro campeonatoPersonalizado(Tabuleiro tabuleiro) {
        System.out.println("Campeonato personalizado selecionado.");
        int numeroTimes = Integer.parseInt(IO.readln("Digite o número de clubes que deseja adicionar:"));

        if (numeroTimes < 10){
            System.out.println("O número mínimo de clubes é 10. Definindo para 10 clubes.");
            numeroTimes = 10;
        } else if (numeroTimes > 40) {
            System.out.println("O número máximo de clubes é 40. Definindo para 40 clubes.");
            numeroTimes = 40;
        }

        Clube[] clubesPersonalizados = new Clube[numeroTimes];
        for (int i = 0; i < numeroTimes; i++) {
            String nome = IO.readln("Digite o nome do clube " + (i + 1) + ":");
            double valorAquisicao = Double.parseDouble(IO.readln("Digite o valor de aquisição do clube " + (i + 1) + ":"));
            clubesPersonalizados[i] = new Clube(nome, valorAquisicao);
        }
        tabuleiro.criarTabuleiro(clubesPersonalizados);
        return tabuleiro;
    }

    public static void exibirTabuleiro(Tabuleiro tabuleiro) {
        System.out.println("Exibindo o tabuleiro:");
        tabuleiro.exibirTabuleiro();
    }
}
