# Futebol Manager

Aplicação de console desenvolvida em Java para simular um jogo de tabuleiro estratégico baseado em clubes de futebol.

O projeto utiliza uma lista duplamente ligada circular para o tabuleiro, pilhas próprias para o baralho e descarte e uma fila própria para o histórico das rodadas.

## Requisitos

- JDK 25 recomendado para executar o `void main()` simplificado usado pelo projeto.
- Para compatibilidade com Java 17 ou superior, o método de entrada deve ser convertido para:

```java
public class Main {
    public static void main(String[] args) {
        Menu.exibirMenu();
    }
}
```

## Compilação e execução no IntelliJ IDEA

1. Abra o projeto no IntelliJ IDEA.
2. Configure o SDK do projeto para JDK 17 ou superior.
3. Marque a pasta `src` como **Sources Root**.
4. Execute a classe `Main`.

## Compilação pelo terminal no Windows

Na pasta raiz do projeto:

```powershell
javac -d out (Get-ChildItem -Path . -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out Main
```

## Como jogar

1. Carregue o campeonato pré-definido ou crie um campeonato personalizado.
2. Cadastre jogadores pré-definidos ou crie novos jogadores.
3. Inicie o jogo no menu principal.
4. Escolha a opção de jogar turno para lançar dois dados.
5. O jogador percorre uma casa por vez seguindo `proxima` ou `anterior`.
6. O efeito da casa final é aplicado automaticamente.
7. Use o histórico para consultar os últimos turnos.
8. O relatório final é exibido ao encerrar a partida.

## Estruturas obrigatórias

- `estrutura/Tabuleiro.java`: lista duplamente ligada circular do tabuleiro.
- `estrutura/Posicao.java`: nó da lista circular.
- `estrutura/Baralho.java`: interface compatível do baralho.
- `services/Baralhoservice.java`: pilhas manualmente ligadas do baralho e descarte.
- `estrutura/FilaHistorico.java`: fila própria limitada dos últimos registros.

Classes Java prontas como `LinkedList`, `Stack`, `Queue`, `Deque`, `ArrayDeque`, `Vector` e `PriorityQueue` não são utilizadas nas estruturas centrais.

## Organização das classes

- `modelos`: entidades do jogo.
- `estrutura`: tabuleiro, posições, menu e fila histórica.
- `services`: regras da partida, cobranças, cartas e relatório.
- `configs`: dados pré-definidos e configurações padrão.
- `interfaces`: interface comum das casas do tabuleiro.

## Regras principais

- Dois jogadores são suficientes para iniciar uma partida.
- O jogo aceita até seis jogadores.
- São necessários pelo menos dez clubes.
- Ao passar pelo início avançando, o jogador recebe patrocínio e aumenta uma temporada.
- Retrocessos não pagam patrocínio e registram voltas pendentes.
- Clubes sem proprietário podem ser comprados.
- O proprietário recebe taxas de mando dos visitantes.
- Clubes sem proprietário ou visitados por adversários têm multiplicador aumentado até 2,0.
- Folha salarial cobra 1% do valor original dos clubes.
- Premiação paga 2% do valor original dos clubes.
- Cobranças fazem venda forçada pelo menor valor original até a dívida ser coberta.
- Falência elimina o jogador e devolve seus clubes ao banco.

## Documentação completa

Consulte `DOCUMENTACAO.md` para requisitos da equipe individual, justificativas das estruturas, screenshots, divisão do trabalho e declaração de uso de IA.

