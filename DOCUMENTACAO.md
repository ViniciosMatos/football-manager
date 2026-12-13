# Documentação — Futebol Manager

## 1. Identificação do projeto

- Projeto: Futebol Manager
- Disciplina: Algoritmos e Estruturas de Dados
- Instituição: Universidade Luterana do Brasil — Campus Torres
- Escopo: trabalho individual

Não estão implementados Leilão, Série B e fila de rebaixados.

## 2. Resumo do jogo

O Futebol Manager é um jogo de tabuleiro executado no console. Cada jogador possui saldo, posição no tabuleiro e clubes adquiridos. O jogo alterna turnos, lança dados, percorre casas, aplica efeitos financeiros e mantém o histórico das últimas ações.

A partida termina ao atingir o número máximo de rodadas ou quando resta somente um jogador não eliminado.

## 3. Estrutura de jogadores e clubes

Os jogadores são armazenados em `ArrayList<Jogador>` no `Tabuleiro`. Essa estrutura foi escolhida porque permite:

- inserir jogadores em ordem de cadastro;
- remover jogadores por nome ou índice;
- buscar jogadores pelo índice ou por nome;
- percorrer jogadores na ordem dos turnos;
- manter até seis jogadores.

Os clubes são armazenados em `ArrayList<Clube>` como estrutura auxiliar e cadastrados na montagem do tabuleiro.

Atributos de `Jogador`:

- nome;
- saldo;
- posição atual;
- clubes adquiridos;
- temporadas completas;
- voltas pendentes;
- taxas recebidas;
- estado eliminado.

Atributos de `Clube`:

- nome;
- valor original de aquisição;
- taxa de mando base;
- multiplicador;
- proprietário;
- total de taxas cobradas.

### Screenshot S1 — Jogadores

![img_1.png](img_1.png)

Legenda: `[S1] Cadastro e listagem de jogadores, mostrando nome, saldo e status.`

### Screenshot S2 — Clubes

![img_2.png](img_2.png)

Legenda: `[S2] Cadastro e listagem de clubes, mostrando nome, valor de aquisição e taxa de mando.`

## 4. Lista duplamente ligada circular

O tabuleiro é uma lista duplamente ligada circular formada por objetos `Posicao`.

Cada posição contém:

- referência para a posição anterior;
- referência para a posição próxima;
- uma casa do tipo `Clube` ou `CasaEspecial`.

```java
Posicao atual = jogador.getPosicaoAtual();

for (int i = 0; i < casas; i++) {
    atual = atual.getProxima();
}

jogador.setPosicaoAtual(atual);
atual.adicionarJogador(jogador);
```

O movimento normal percorre `proxima`. Cartas de retrocesso percorrem `anterior`. O fluxo não utiliza índice ou módulo para calcular a posição.

### Screenshot S3 — Tabuleiro criado

![img_3.png](img_3.png)

Legenda: `[S3] Tabuleiro criado, evidenciando início, clubes, casas especiais e ligação da última casa com a primeira.`

## 5. Pilha do baralho e descarte

O baralho é implementado manualmente por nós de `Carta` ligados pelo atributo `proximaCarta`.

- `topoBaralho`: topo da pilha de compra.
- `topoDescarte`: topo da pilha de descarte.
- `tirarCarta()`: remove o topo e envia a carta ao descarte.
- `reabastecer()`: reúne cartas descartadas, embaralha e recria o baralho.

O embaralhamento utiliza Fisher-Yates:

```java
for (int i = cartas.length - 1; i > 0; i--) {
    int j = random.nextInt(i + 1);

    Carta temporaria = cartas[i];
    cartas[i] = cartas[j];
    cartas[j] = temporaria;
}
```

### Screenshot S4 — Sorte/Revés

![img_4.png](img_4.png)

Legenda: `[S4] Sorte/Revés: jogador na casa, carta do topo, efeito aplicado e resultado visível. (Além do patrocínio da casa de início, o jogador recebeu uma carta sobre patrocínio extra.)`

## 6. Fila do histórico

O histórico é uma fila limitada implementada manualmente em `FilaHistorico`.

Cada entrada contém:

- número da rodada;
- nome do jogador;
- dois dados;
- casa de destino;
- efeito aplicado;
- saldo antes;
- saldo depois.

Ao atingir a capacidade configurada, a entrada mais antiga é descartada. A fila pode ser percorrida sem remover registros.

### Screenshot S7 — Histórico

![img_5.png](img_5.png)

Legenda: `[S7] Histórico com mais de oito registros exibidos sem remoção da fila.`

## 7. Passagem pelo início

Ao avançar, cada passagem pela casa Início verifica:

- se existe volta pendente, ela é consumida e não há patrocínio;
- caso contrário, o jogador recebe o patrocínio e incrementa temporadas.

Ao retroceder, cruzar o Início registra uma volta pendente. Retroceder não concede patrocínio.

### Screenshot S8 — Patrocínio

![img_6.png](img_6.png)

Legenda: `[S8] Passagem pelo Início, patrocínio recebido e temporada incrementada.`

## 8. Compra e taxa de mando

Quando o jogador para em um clube sem proprietário:

- pode comprar pelo valor original;
- pode recusá-lo;
- não compra quando o saldo é insuficiente.

Uma visita sem compra não é visita de aquisição e aumenta o multiplicador até 2,0.

Quando o clube pertence a outro jogador:

- o visitante paga a taxa multiplicada;
- o proprietário recebe o mesmo valor efetivamente pago;
- o multiplicador aumenta após a visita;
- o proprietário tem a taxa recebida acumulada;
- o clube acumula o total cobrado.

```java
double taxa = PagamentoService.arredondar(
        clube.getTaxaMando() * clube.getMultiplicador());

double taxaRecebida = PagamentoService.pagarAoOutro(
        jogador, clube.getDono(), taxa);
```

### Screenshot S10 — Compra

![img_7.png](img_7.png)

Legenda: `[S10] Compra de clube com confirmação e saldo atualizado.`

### Screenshot S11 — Taxa de mando

![img_8.png](img_8.png)

Legenda: `[S11] Taxa de mando, débito do visitante, crédito do proprietário e multiplicador atualizado.`

## 9. Pagamentos e falência

O pagamento é processado em `PagamentoService`.

Fluxo:

1. usa o saldo do devedor;
2. vende clubes do menor para o maior valor original;
3. vende cada clube por 50% do valor original;
4. devolve clubes vendidos ao banco;
5. reinicia o multiplicador;
6. elimina o jogador se a dívida não puder ser coberta;
7. zera o patrimônio do eliminado.

### Screenshot S13 — Crise financeira

![img.png](img.png)

legenda: `As configurações de partida foram alteradas para demonstrar a venda forçada e a falência. O jogador com dívida não consegue cobri-la e é eliminado.`


## 10. Relatório final

O relatório usa inserção manual para montar o ranking por patrimônio.

- desempate por maior saldo;
- eliminados ficam abaixo dos ativos;
- campeão recebe maior patrimônio;
- temporadas completas são exibidas;
- quantidade de clubes é exibida;
- jogador que mais arrecadou em taxas é exibido;
- clube que mais cobrou taxas é exibido;
- histórico final é exibido.

```java
for (int i = 1; i < ranking.size(); i++) {
    Jogador atual = ranking.get(i);
    int j = i - 1;

    while (j >= 0 && comparar(atual, ranking.get(j)) < 0) {
        ranking.set(j + 1, ranking.get(j));
        j--;
    }

    ranking.set(j + 1, atual);
}
```

### Screenshot S14 — Encerramento

![img_9.png](img_9.png)

Legenda: `[S14] Encerramento da partida com classificação, estatísticas e histórico final.`

## 11. Configurações e recursos de teste

Configurações padrão:

- saldo inicial: R$ 1.000.000;
- patrocínio: R$ 100.000;
- máximo de rodadas: 60;
- capacidade do histórico: 10;
- máximo de seis jogadores;
- máximo de 40 clubes;
- mínimo de dois jogadores;
- mínimo de dez clubes.

Os dados pré-definidos podem ser utilizados pelas opções do menu principal. A semente configurada é aplicada ao gerador dos dados e ao embaralhamento.

## 12. Divisão do trabalho

Projeto realizado individualmente.

Tarefas implementadas:

- estrutura do tabuleiro;
- CRUD de jogadores e clubes;
- turnos e movimento;
- efeitos das casas;
- pagamentos e falência;
- baralho e descarte;
- histórico;
- ranking e relatório;
- menus e configurações.

## 13. Declaração de uso de IA

Utilizei ferramentas de inteligência artificial como apoio para compreender conceitos, revisar trechos de código, identificar erros e elaborar a documentação deste projeto.

A implementação, testes e decisões finais foram realizados por mim. Todo o código gerado com apoio da IA foi revisado, ajustado e testado antes da entrega.


A IA foi utilizada como ferramenta auxiliar de programação, sem implementar integralmente o projeto. Ela contribuiu principalmente com:

- organização das classes e pastas;
- correção de erros;
- explicação de estruturas de dados;
- implementação e revisão de regras do jogo;
- elaboração de partes da documentação.
