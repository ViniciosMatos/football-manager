package estrutura;

public class Menu {
    Tabuleiro tabuleiro;
    public static void exibirMenu() {
        System.out.println("=== Menu ===");
        System.out.println("1. Usar campeonato pré-definido");
        System.out.println("2. Criar campeonato personalizado");
        System.out.println("3. Exibir Tabuleiro");
        System.out.println("4. Sair");
    }

    public static void campeonatoPreDefinido() {
        System.out.println("Campeonato pré-definido selecionado.");

    }

    public static void campeonatoPersonalizado() {
        System.out.println("Campeonato personalizado selecionado.");
        // Lógica para criar o campeonato personalizado
    }

    public static void exibirTabuleiro(Tabuleiro tabuleiro) {
        System.out.println("Exibindo o tabuleiro:");
        tabuleiro.exibirTabuleiro();
    }
}
