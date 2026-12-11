package estrutura;

import configs.ClubesPreDefinidos;
import configs.JogadoresPreDefinidos;
import modelos.Clube;
import modelos.Jogador;
import services.Jogo;


public class Menu {
    public static void exibirMenu() {
        boolean menu = true;

        Tabuleiro tabuleiro = new Tabuleiro();
        while (menu) {

            System.out.println("=== Menu ===");
            System.out.println("1. Usar campeonato pré-definido");
            System.out.println("2. Criar campeonato personalizado");
            System.out.println("3. Usar jogadores pré-definidos");
            System.out.println("4. Criar novos jogadores");
            System.out.println("5. Editar Clubes");
            System.out.println("6. Editar jogadores");
            System.out.println("7. Iniciar jogo");
            System.out.println("0. Sair");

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
                        jogadoresPreDefinidos(tabuleiro);
                        break;
                    case 4:
                        criarNovosJogadores(tabuleiro);
                        break;
                    case 5:
                         editarClubes(tabuleiro);
                        break;
                    case 6:
                         editarJogadores(tabuleiro);
                        break;
                    case 7:
                        iniciarJogo(tabuleiro);
                        break;
                    case 0:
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

    public static void jogadoresPreDefinidos(Tabuleiro tabuleiro) {
        System.out.println("Jogadores pré-definidos selecionados.");
        for (Jogador jogador:
         JogadoresPreDefinidos.criarJogadoresPreDefinidos()) {
            tabuleiro.adicionarJogador(jogador);
        }

        // ver pq ta tentando adicionar varias vezes
    }

    public static void criarNovosJogadores(Tabuleiro tabuleiro) {
        System.out.println("Criar novos jogadores selecionado.");
        int numeroJogadores = Integer.parseInt(IO.readln("Digite o número de jogadores que deseja adicionar:"));

        if (numeroJogadores < 2){
            System.out.println("O número mínimo de jogadores é 2. Definindo para 2 jogadores.");
            numeroJogadores = 2;
        } else if (numeroJogadores > 6) {
            System.out.println("O número máximo de jogadores é 6. Definindo para 6 jogadores.");
            numeroJogadores = 6;
        }

        for (int i = 0; i < numeroJogadores; i++) {
            String nome = IO.readln("Digite o nome do jogador " + (i + 1) + ":");
            Jogador novoJogador = new Jogador(nome, tabuleiro.getInicio());
            tabuleiro.adicionarJogador(novoJogador);
        }
    }

    public static void editarClubes(Tabuleiro tabuleiro) {
        IO.println("------- CLUBES CADASTRADOS -------");
        for (Posicao posicao = tabuleiro.getInicio(); posicao != null; posicao = posicao.getProxima()) {
            if (posicao.getDadoCasa() instanceof Clube) {
                Clube clube = (Clube) posicao.getDadoCasa();
                IO.println("Nome: " + clube.getNome() + ", Valor de Aquisição: " + clube.getValorAquisicao());
            }
            if (posicao.getProxima() == tabuleiro.getInicio()) {
                break;
            }
        }
    }

    public static void editarJogadores(Tabuleiro tabuleiro) {
        IO.println("------- JOGADORES CADASTRADOS -------");
        for (Jogador jogador : tabuleiro.getJogadores()) {
            if (jogador != null) {
                IO.println("Nome: " + jogador.getNome() + ", Patrimônio: " + jogador.getSaldo());
            }
        }
        IO.println("-----------------------");
        int opcao = Integer.parseInt(IO.readln("1 - Adicionar Jogador\n2 - Remover Jogador\n3 - Editar jogador\n0 - Voltar\nDigite a opção desejada: "));

        try {
            switch (opcao) {
                case 1:
                    Jogador novoJogador = new Jogador(IO.readln("Digite o nome do novo jogador: "), tabuleiro.getInicio());
                    tabuleiro.adicionarJogador(novoJogador);
                    break;
                case 2:
                    String nomeRemover = IO.readln("Digite o nome do jogador que deseja remover: ");
                    tabuleiro.removerJogador(nomeRemover);
                    break;
                case 3:
                    int index = Integer.parseInt(IO.readln("Digite o índice do jogador que deseja editar (0 a " + (tabuleiro.getJogadores().size() - 1) + "): "));
                    String novoNome = IO.readln("Digite o novo nome do jogador: ");
                    tabuleiro.editarJogador(index, novoNome);
                    break;
                case 0:
                    IO.println("Voltando ao menu principal.");
                    break;
                default:
                    IO.println("Opção inválida.");
            }
        } catch (NumberFormatException e) {
            IO.println("Entrada inválida. Por favor, insira um número.");
        }
    }

    public static void exibirTabuleiro(Tabuleiro tabuleiro) {
        System.out.println("Exibindo o tabuleiro:");
        tabuleiro.exibirTabuleiro();
    }

    public static void iniciarJogo(Tabuleiro tabuleiro) {
        Jogo jogo = new Jogo(tabuleiro);
        jogo.iniciarJogo();
    }
}
