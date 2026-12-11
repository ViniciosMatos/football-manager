# Estrutura do Futebol Manager

Este documento propõe uma organização de pastas e classes para implementar o sistema descrito em `src\README.md`. O escopo considerado é o de **1 integrante**: não inclui as casas Leilão e Série B, nem a fila de rebaixados. As estruturas obrigatórias que permanecem são o tabuleiro em lista duplamente ligada circular, o baralho e descarte em pilhas próprias e o histórico em fila própria.

> Esta é a estrutura recomendada para organizar a implementação; não significa que todas as pastas e classes abaixo já existam no projeto.

## Pastas

```text
footbal-manager\
|-- src\
|   |-- main\
|   |   |-- java\
|   |   |   |-- br\
|   |   |   |   |-- edu\
|   |   |   |   |   |-- ulbra\
|   |   |   |   |   |   |-- futebolmanager\
|   |   |   |   |   |   |   |-- Main.java
|   |   |   |   |   |   |   |-- modelo\
|   |   |   |   |   |   |   |-- estrutura\
|   |   |   |   |   |   |   |-- servico\
|   |   |   |   |   |   |   |-- console\
|   |   |   |   |   |   |   |-- util\
|   |   |-- test\
|   |       |-- java\
|   |           |-- br\edu\ulbra\futebolmanager\
|   |-- README.md
|-- ESTRUTURA.md
|-- footbal-manager.iml
```

`src\main\java` contém o código da aplicação, separado por responsabilidade. `src\test\java` é reservado a testes automatizados, caso sejam adicionados. O README fornecido está atualmente em `src\README.md`; pode permanecer nesse local ou ser movido para a raiz para facilitar a consulta. Se a estrutura de pastas Java for adotada, o diretório `src\main\java` deve ser marcado como raiz de código-fonte no IntelliJ.

## Classes e responsabilidades

### Entrada e interação

| Classe | Pacote | Responsabilidade |
|---|---|---|
| `Main` | `futebolmanager` | Inicia o programa e encaminha para os menus de configuração ou partida. |
| `MenuConsole` | `console` | Exibe menus, lê opções e coordena as operações solicitadas pelo usuário. |
| `LeitorConsole` | `console` | Lê e valida textos, opções, números e valores monetários sem encerrar o programa por uma entrada inválida. |

### Modelo do jogo

| Classe | Pacote | Responsabilidade |
|---|---|---|
| `Jogo` | `modelo` | Mantém o estado da partida: jogadores, clubes, tabuleiro, rodada, configurações e ordem dos turnos. |
| `ConfiguracaoPartida` | `modelo` | Guarda saldo inicial, patrocínio, limite de rodadas, capacidade do histórico e semente aleatória. |
| `modelos.Jogador` | `modelo` | Guarda nome, saldo, posição, clubes, temporadas, voltas pendentes, estatísticas e estado de eliminação. |
| `Time` | `modelo` | Representa um clube com nome, valor original, taxa base, proprietário e multiplicador de mando. |
| `estrutura.Posicao` | `modelo` | É um nó do tabuleiro e contém referências para a posição anterior e a próxima, além da casa representada. |
| `TipoCasa` | `modelo` | Enumera as casas desta modalidade: Início, Sorte/Revés, Folha Salarial, Premiação e modelos.Clube. |
| `Carta` | `modelo` | Guarda o identificador e a descrição de um efeito do baralho. |
| `RegistroTurno` | `modelo` | Registra rodada, jogador, dados, destino e efeito para o histórico. |

### Estruturas de dados

| Classe | Pacote | Responsabilidade |
|---|---|---|
| `estrutura.Tabuleiro` | `estrutura` | Monta e percorre a lista duplamente ligada circular. Distribui casas especiais pela fórmula do README e preenche as demais posições com clubes. |
| `Pilha<T>` | `estrutura` | Implementa manualmente operações LIFO, como empilhar, desempilhar e consultar o topo. Não usa `Stack` ou `Deque` da biblioteca. |
| `Baralho` | `estrutura` | Mantém a pilha de compra e a pilha de descarte; quando necessário, reúne, embaralha com Fisher-Yates e recarrega as cartas. |
| `FilaHistorico` | `estrutura` | Implementa manualmente uma fila limitada; ao atingir a capacidade, descarta a entrada mais antiga e permite consultar os registros sem removê-los. |

Os cadastros de jogadores e clubes podem usar `ArrayList` como estrutura auxiliar, conforme permitido no README. A ordem da lista de jogadores preserva a ordem de cadastro dos turnos. Estruturas da biblioteca que substituam as estruturas obrigatórias — como `LinkedList`, `Stack`, `Queue`, `Deque` e equivalentes — não devem ser usadas para o tabuleiro, baralho ou histórico.

### Regras e operações

| Classe | Pacote | Responsabilidade |
|---|---|---|
| `CadastroService` | `servico` | Executa CRUD de jogadores e clubes, verificando limites, nomes duplicados e valores positivos. |
| `PartidaService` | `servico` | Executa o turno: lança os dados, move nó a nó, identifica a casa de destino e solicita a aplicação do efeito. |
| `EfeitoCasaService` | `servico` | Aplica patrocínio, compra de clube, taxa de mando, folha salarial, premiação e retirada de carta. |
| `PagamentoService` | `servico` | Processa cobranças, venda forçada dos clubes do menor para o maior valor original e falência. Ao devolver um clube ao banco, também reinicia seu multiplicador. |
| `BaralhoService` | `servico` | Aplica os efeitos das cartas, incluindo movimento para frente ou para trás e o efeito da casa de destino. Uma casa Sorte/Revés alcançada por carta não retira outra carta. |
| `RelatorioService` | `servico` | Ordena manualmente o ranking final e apresenta campeão, patrimônio, temporadas, clubes, taxas e histórico. |
| `Dinheiro` | `util` | Centraliza a conversão, o arredondamento em centavos e a formatação de valores monetários. |

Leilão, Série B e fila de rebaixados foram deixados fora desta estrutura porque o README dispensa esses itens para uma equipe de 1 integrante. Se o escopo da equipe mudar, eles devem ser adicionados ao modelo e aos serviços, incluindo a estrutura de fila exigida para rebaixados.

## Relações principais

```text
Main
 `-- MenuConsole
     |-- CadastroService --> modelos.Jogador, Time
     `-- PartidaService --> Jogo
                         |-- estrutura.Tabuleiro --> estrutura.Posicao --> Time ou TipoCasa
                         |-- BaralhoService --> Baralho --> Pilha<Carta>
                         |-- PagamentoService --> modelos.Jogador, Time
                         `-- FilaHistorico --> RegistroTurno

RelatorioService --> Jogo, modelos.Jogador, Time, FilaHistorico
```

## Fluxo resumido de um turno

1. `PartidaService` seleciona o próximo jogador ativo e obtém dois dados aleatórios ou informados no modo de teste.
2. O jogador avança percorrendo as referências `proxima`, uma posição por passo. Cartas de retrocesso percorrem `anterior`.
3. Cada passagem para frente pelo Início trata temporadas, voltas pendentes e patrocínio; retroceder pelo Início registra uma volta pendente, mas não paga patrocínio.
4. `EfeitoCasaService` aplica o efeito do destino. Cobranças e créditos passam pelo `PagamentoService`.
5. O turno é acrescentado à `FilaHistorico`; a partida verifica o limite de rodadas e a condição de encerramento.
6. Ao encerrar, `RelatorioService` produz a classificação e as estatísticas finais.

## Organização das regras de dados

- Valores financeiros devem ser representados em centavos (`long`) para evitar erros de ponto flutuante em pagamentos e cálculos.
- O valor original de um clube não muda após cadastro ou compra; o multiplicador afeta apenas a taxa cobrada.
- A montagem do tabuleiro pode usar vetores temporários para distribuir as casas, mas durante o movimento do jogo deve percorrer as ligações dos nós — sem cálculo de posição por módulo ou busca por índice.
- A ordenação do ranking deve ser implementada manualmente; não utilizar `Collections.sort` ou `Arrays.sort` para essa finalidade.
