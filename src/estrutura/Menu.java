package estrutura;

import configs.ClubesPreDefinidos;
import configs.ConfiguracoesPadrao;
import configs.JogadoresPreDefinidos;
import java.util.ArrayList;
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
            System.out.println("8. Editar configurações padrão");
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
                    case 8:
                        editarConfiguracoesPadrao(tabuleiro);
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
        if (!tabuleiro.temClubes()) {
            IO.println("Crie os clubes antes de adicionar os jogadores.");
            return;
        }

        System.out.println("Jogadores pré-definidos selecionados.");
        for (Jogador jogador : JogadoresPreDefinidos.criarJogadoresPreDefinidos()) {
            tabuleiro.adicionarJogador(jogador);
        }
    }

    public static void criarNovosJogadores(Tabuleiro tabuleiro) {
        if (!tabuleiro.temClubes()) {
            IO.println("Crie os clubes antes de adicionar os jogadores.");
            return;
        }

        System.out.println("Criar novos jogadores selecionado.");
        int numeroJogadores;

        try {
            numeroJogadores = Integer.parseInt(
                    IO.readln("Digite o número de jogadores que deseja adicionar:"));
        } catch (NumberFormatException e) {
            IO.println("Entrada inválida. Informe um número inteiro.");
            return;
        }

        if (numeroJogadores < 2){
            System.out.println("O número mínimo de jogadores é 2. Definindo para 2 jogadores.");
            numeroJogadores = 2;
        } else if (numeroJogadores > 6) {
            System.out.println("O número máximo de jogadores é 6. Definindo para 6 jogadores.");
            numeroJogadores = 6;
        }

        int quantidadeAtual = tabuleiro.getJogadores().size();
        int espacosRestantes = ConfiguracoesPadrao.getNumMaxJogadores()
                - tabuleiro.getJogadores().size();

        if (espacosRestantes <= 0) {
            IO.println("Não é possível criar jogadores: todos os espaços para jogadores estão ocupados.");
            return;
        }

        if (numeroJogadores > espacosRestantes) {
            IO.println("Há somente " + espacosRestantes
                    + " espaço(s) disponível(is). Foram adicionados até esse limite.");
            numeroJogadores = espacosRestantes;
        }


        for (int i = 0; i < numeroJogadores; i++) {
            String nome = IO.readln("Digite o nome do jogador " + (i + 1) + ":");
            Jogador novoJogador = new Jogador(nome, tabuleiro.getInicio());
            tabuleiro.adicionarJogador(novoJogador);
        }
    }

    public static void editarClubes(Tabuleiro tabuleiro) {
        boolean voltando = false;

        while (!voltando) {
            ArrayList<Clube> clubes = tabuleiro.getClubes();
            IO.println("------- CLUBES CADASTRADOS -------");

            if (clubes.isEmpty()) {
                IO.println("Nenhum clube cadastrado.");
            }

            for (int i = 0; i < clubes.size(); i++) {
                Clube clube = clubes.get(i);
                IO.println(i + " - " + clube.getNome()
                        + " | Aquisição: R$ " + clube.getValorAquisicao()
                        + " | Taxa de mando: R$ " + clube.getTaxaMando());
            }

            IO.println("1 - Cadastrar clube");
            IO.println("2 - Editar clube");
            IO.println("3 - Remover clube");
            IO.println("0 - Voltar");

            try {
                int opcao = Integer.parseInt(IO.readln("Opção:"));

                switch (opcao) {
                    case 1:
                        String nome = IO.readln("Nome do clube:").trim();
                        if (nome.isEmpty()) {
                            IO.println("Nome não pode ser vazio.");
                            break;
                        }

                        double valor = Double.parseDouble(
                                IO.readln("Valor de aquisição:"));
                        if (valor <= 0) {
                            IO.println("Valor deve ser positivo.");
                            break;
                        }

                        tabuleiro.adicionarClube(new Clube(nome, valor));
                        break;

                    case 2:
                        int indexEditar = Integer.parseInt(IO.readln("Índice do clube:"));
                        if (indexEditar < 0 || indexEditar >= clubes.size()) {
                            IO.println("Índice inválido.");
                            break;
                        }

                        String novoNome = IO.readln("Novo nome:").trim();
                        if (novoNome.isEmpty()) {
                            IO.println("Nome não pode ser vazio.");
                            break;
                        }

                        double novoValor = Double.parseDouble(
                                IO.readln("Novo valor de aquisição:"));
                        if (novoValor <= 0) {
                            IO.println("Valor deve ser positivo.");
                            break;
                        }

                        double novaTaxa = Double.parseDouble(
                                IO.readln("Nova taxa de mando:"));
                        if (novaTaxa < 0) {
                            IO.println("Taxa não pode ser negativa.");
                            break;
                        }

                        tabuleiro.editarClube(indexEditar, novoNome,
                                novoValor, novaTaxa);
                        break;

                    case 3:
                        int indexRemover = Integer.parseInt(IO.readln("Índice do clube:"));
                        tabuleiro.removerClube(indexRemover);
                        break;

                    case 0:
                        voltando = true;
                        break;

                    default:
                        IO.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                IO.println("Entrada inválida. Informe um número válido.");
            }
        }
    }

    public static void editarJogadores(Tabuleiro tabuleiro) {
        boolean voltando = false;

        while (!voltando) {
            ArrayList<Jogador> jogadores = tabuleiro.getJogadores();

            IO.println("------- JOGADORES CADASTRADOS -------");
            if (jogadores.isEmpty()) {
                IO.println("Nenhum jogador cadastrado.");
            }

            for (int i = 0; i < jogadores.size(); i++) {
                Jogador jogador = jogadores.get(i);
                IO.println(i + " - " + jogador.getNome()
                        + " | Saldo: R$ " + jogador.getSaldo()
                        + " | Status: "
                        + (jogador.isEliminado() ? "Eliminado" : "Ativo"));
            }

            IO.println("1 - Cadastrar jogador");
            IO.println("2 - Remover jogador");
            IO.println("3 - Editar nome");
            IO.println("0 - Voltar");

            try {
                int opcao = Integer.parseInt(IO.readln("Opção:"));

                switch (opcao) {
                    case 1:
                        if (!tabuleiro.temClubes()) {
                            IO.println("Crie os clubes antes de adicionar jogadores.");
                            break;
                        }

                        int quantidadeAtual = tabuleiro.getJogadores().size();
                        int espacosRestantes = ConfiguracoesPadrao.getNumMaxJogadores() - quantidadeAtual;

                        if (espacosRestantes <= 0) {
                            IO.println("Não é possível criar jogadores: todos os espaços para jogadores estão ocupados.");
                            break;
                        }

                        String nomeNovo = IO.readln("Nome do jogador:").trim();
                        if (nomeNovo.isEmpty()) {
                            IO.println("Nome não pode ser vazio.");
                            break;
                        }

                        tabuleiro.adicionarJogador(
                                new Jogador(nomeNovo, tabuleiro.getInicio()));
                        break;

                    case 2:
                        int indexRemover = Integer.parseInt(
                                IO.readln("Índice do jogador:"));
                        if (indexRemover < 0 || indexRemover >= jogadores.size()) {
                            IO.println("Índice inválido.");
                            break;
                        }
                        tabuleiro.removerJogador(jogadores.get(indexRemover).getNome());
                        break;

                    case 3:
                        int indexEditar = Integer.parseInt(
                                IO.readln("Índice do jogador:"));
                        if (indexEditar < 0 || indexEditar >= jogadores.size()) {
                            IO.println("Índice inválido.");
                            break;
                        }

                        String novoNome = IO.readln("Novo nome:").trim();
                        if (novoNome.isEmpty()) {
                            IO.println("Nome não pode ser vazio.");
                            break;
                        }

                        tabuleiro.editarJogador(indexEditar, novoNome);
                        break;

                    case 0:
                        voltando = true;
                        break;

                    default:
                        IO.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                IO.println("Entrada inválida. Informe um número inteiro.");
            }
        }
    }

    public static void iniciarJogo(Tabuleiro tabuleiro) {
        if (!tabuleiro.temClubes()) {
            IO.println("Crie os clubes antes de iniciar o jogo.");
            return;
        }

        if (tabuleiro.getJogadores().size() < 2) {
            IO.println("Cadastre pelo menos dois jogadores antes de iniciar o jogo.");
            return;
        }

        Jogo jogo = new Jogo(tabuleiro);
        jogo.iniciarJogo();
    }

    public static void editarConfiguracoesPadrao(Tabuleiro tabuleiro) {
        boolean editando = true;

        while (editando) {
            IO.println("=== Configurações ===");
            IO.println("1. Máximo de clubes: " + ConfiguracoesPadrao.getNumMaxClubes());
            IO.println("2. Máximo de jogadores: " + ConfiguracoesPadrao.getNumMaxJogadores());
            IO.println("3. Saldo inicial: R$ " + ConfiguracoesPadrao.getPatrimonioInicial());
            IO.println("4. Patrocínio por volta: R$ " + ConfiguracoesPadrao.getPatrocinioInicial());
            IO.println("5. Máximo de rodadas: " + ConfiguracoesPadrao.getNumRodadas());
            IO.println("6. Capacidade do histórico: " + ConfiguracoesPadrao.getCapacidadeHistorico());
            IO.println("7. Semente aleatória: " + ConfiguracoesPadrao.getSemente());
            IO.println("0. Voltar");

            try {
                int opcao = Integer.parseInt(IO.readln("Opção:"));

                switch (opcao) {
                    case 1:
                        int clubes = Integer.parseInt(IO.readln("Novo máximo de clubes:"));
                        ConfiguracoesPadrao.setNumMaxClubes(clubes);
                        break;
                    case 2:
                        int jogadores = Integer.parseInt(IO.readln("Novo máximo de jogadores:"));
                        ConfiguracoesPadrao.setNumMaxJogadores(jogadores);
                        break;
                    case 3:
                        double saldo = Double.parseDouble(
                                IO.readln("Novo saldo inicial:"));
                        if (saldo <= 0) {
                            IO.println("Saldo inicial deve ser positivo.");
                            break;
                        }
                        ConfiguracoesPadrao.setPatrimonioInicial(saldo);
                        tabuleiro.atualizarSaldoInicialDosJogadores(saldo);
                        IO.println("Saldo inicial atualizado para todos os jogadores cadastrados.");
                        break;
                    case 4:
                        double patrocinio = Double.parseDouble(IO.readln("Novo patrocínio:"));
                        ConfiguracoesPadrao.setPatrocinioInicial(patrocinio);
                        break;
                    case 5:
                        int rodadas = Integer.parseInt(IO.readln("Novo máximo de rodadas:"));
                        ConfiguracoesPadrao.setNumRodadas(rodadas);
                        break;
                    case 6:
                        int historico = Integer.parseInt(IO.readln("Nova capacidade do histórico:"));
                        ConfiguracoesPadrao.setCapacidadeHistorico(historico);
                        break;
                    case 7:
                        long semente = Long.parseLong(IO.readln("Nova semente:"));
                        ConfiguracoesPadrao.setSemente(semente);
                        break;
                    case 0:
                        editando = false;
                        break;
                    default:
                        IO.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                IO.println("Entrada inválida.");
            }
        }
    }
}
