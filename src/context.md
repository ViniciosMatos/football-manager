
Universidade Luterana do Brasil
ULBRA – Campus Torres
Pró-Reitoria de Graduação



Tipo de atividade:
Prova (  )  Trabalho(X)


Curso:  ADS
Disciplina: Algoritmos e Estruturas de Dados
Data:
Turma:
Professor(a): Juliano Ramos Matos
Peso: 2.5
Nota:
Acadêmico(a): 				     	      n°:


PROJETO SEMESTRAL — FUTEBOL MANAGER
Simulação de um jogo de tabuleiro estratégico com Estruturas de Dados
1. Objetivo
   Desenvolver, em Java, uma aplicação de console que simule um jogo de tabuleiro inspirado no futebol. Cada jogador é um gestor que administra seu dinheiro, compra clubes, cobra taxas de mando de campo, participa de leilões e tenta evitar o rebaixamento para a Série B, buscando o título de campeão.
   O jogo é dividido em rodadas. As estruturas de dados obrigatórias, implementadas manualmente, são:
   Lista Duplamente Ligada Circular — o tabuleiro.
   Pilha — o baralho de cartas (e a pilha de descarte).
   Fila — o histórico de rodadas e a fila de jogadores.
   As demais estruturas (jogadores, clubes, ranking) devem surgir das regras do jogo, escolhidas e justificadas pela equipe.
   1.1 Escopo por tamanho da equipe
   Equipe
   O que entregar
   1 integrante
   Núcleo sem as casas Leilão e Série B. Não há fila de rebaixados (só a fila do histórico), nem screenshots S5, S6 e S12. Sem bônus.
   2 integrantes
   Núcleo completo. Bônus opcionais.
   3 integrantes
   Núcleo completo + pelo menos 1 bônus (Seção 6).

1.2 Uso de IA e forma de correção
O uso de ferramentas de IA é permitido e deve ser declarado na documentação. Não haverá arguição: a correção será feita pela documentação e pelos screenshots do sistema em execução. O código-fonte também deve ser entregue e poderá ser consultado, principalmente para verificar o uso das estruturas obrigatórias e a ausência de classes proibidas (Seção 4.1). O que não estiver evidenciado na documentação não será considerado.
2. Regras do Jogo
   2.1 Glossário
   Turno: a vez de um jogador (lançar dois dados, mover, aplicar o efeito da casa).
   Rodada: ciclo em que todos os jogadores ativos realizam um turno.
   Temporada: ciclo completado a cada passagem pelo Início.
   Valor original do clube: preço de aquisição cadastrado. Não muda, mesmo que o clube tenha sido comprado em leilão por outro valor.
   Patrimônio total: saldo + soma dos valores originais dos clubes do jogador.
   modelos.Jogador ativo: não eliminado e fora da Série B.
   Banco: entidade com recursos ilimitados.
   2.2 O estrutura.Tabuleiro
   Estrutura: Lista Duplamente Ligada Circular. Cada nó é uma casa, com next e prev. O movimento normal é para frente; cartas de retrocesso usam prev, que portanto deve ser usado de fato.
   Composição: uma casa especial de cada tipo + uma casa para cada clube cadastrado. As casas especiais são, nesta ordem: Início, Sorte/Revés, Folha Salarial, Série B, Leilão, Premiação de Títulos. Equipes de 1 integrante omitem Série B e Leilão.
   Distribuição: Suponha que o jogo tenha E casas especiais e N clubes. O tamanho total do tabuleiro será T = N + E posições (índices de 0 a T − 1). As casas especiais são distribuídas uniformemente ao longo do tabuleiro para intercalar com os clubes.
   Posição das Casas Especiais: A k-ésima casa especial (para k = 0 até E − 1) é alocada no índice obtido pela fórmula: posicao = round(k × T / E).
   Posição dos Clubes: Todas as posições restantes que não foram ocupadas por casas especiais são preenchidas sequencialmente pelos clubes, seguindo a ordem de seu cadastro.
   Exemplo Prático: Considere E = 6 casas especiais e N = 12 clubes, gerando um total de T = 18 casas no tabuleiro.
   Cálculo das Casas Especiais (k = 0 a 5): para k = 0 → pos. 0 (Início); k = 1 → pos. 3 (Sorte/Revés); k = 2 → pos. 6 (Folha Salarial); k = 3 → pos. 9 (Série B); k = 4 → pos. 12 (Leilão); k = 5 → pos. 15 (Premiação de Títulos).
   Preenchimento dos Clubes: Os 12 clubes ocuparão as posições livres em ordem: 1, 2, 4, 5, 7, 8, 10, 11, 13, 14, 16 e 17.
   Movimento nó a nó (obrigatório): o jogador percorre o tabuleiro seguindo next ou prev, uma casa por vez. São proibidos índices e aritmética como (posicao + n) % T e métodos do tipo get(i) no fluxo do jogo.
   2.3 Tipos de casas
1. Início — Patrocínio
   Ao chegar ao Início movendo-se para frente (parando ou só passando), o jogador recebe o patrocínio configurado e conta +1 temporada completa.
   Retrocessos nunca concedem patrocínio. Para evitar o exploit “voltar e avançar de novo”, cada jogador tem um contador de voltas pendentes:
   ao sair do Início movendo-se para trás, voltasPendentes aumenta em 1;
   ao chegar ao Início movendo-se para frente, se voltasPendentes > 0 ela diminui em 1 e não há patrocínio (mensagem de “reposição de volta”); caso contrário, o jogador recebe normalmente.
   Parar no Início por retrocesso não gera evento.
   Exemplo: na casa 2, o jogador recua 3 casas (2→1→Início→última casa): ao sair do Início para trás, voltasPendentes = 1. Depois avança 3 (última→Início→1→2): a pendência é quitada e não há patrocínio.
2. modelos.Clube de Futebol
   Sem proprietário: quem parar pode comprá-lo pelo valor de aquisição. Se não quiser ou não puder, ele continua disponível.
   Do próprio jogador: nada acontece.
   De outro jogador: o visitante paga a taxa de mando de campo ao proprietário.
   Valorização: cada clube tem um multiplicador, inicialmente 1,0. A cada visita de quem não é o proprietário, ele aumenta 0,1, até 2,0. Vale também para clubes sem proprietário (quando o visitante não compra). A visita em que o jogador compra o clube não conta. Se o clube voltar ao banco, o multiplicador volta a 1,0.
   Taxa cobrada = taxa base × multiplicador, arredondada para centavos. O proprietário recebe exatamente o que o visitante paga.
   Exemplo com taxa base de R$ 100.000:
   Visitas de adversários
   Multiplicador
   Taxa cobrada
   Inicial
   1,0
   R$ 100.000
   1ª
   1,1
   R$ 110.000
   5ª
   1,5
   R$ 150.000
   10ª ou mais
   2,0
   R$ 200.000

3. Folha Salarial
   O jogador paga ao banco 1% do valor original de cada clube que possui (um clube de R$ 500.000 custa R$ 5.000). Quem não possui clubes não paga nada, e o sistema exibe uma mensagem informando isso.
4. Premiação de Títulos
   O jogador recebe do banco 2% do valor original de cada clube que possui (um clube de R$ 500.000 rende R$ 10.000). Quem não possui clubes não recebe nada, e o sistema exibe uma mensagem informando isso.
5. Série B — Rebaixamento
   Omitida para equipes de 1 integrante. Parar nesta casa, ou tirar uma carta de rebaixamento, rebaixa o jogador.
   O jogador permanece no nó da Série B, ganha +1 rebaixamento na estatística.
   Na Série B, ele não joga turnos normais, mas mantém seus clubes e continua recebendo taxas deles.
   Permanência de até 3 turnos. Na Série B o jogador permanece jogando os dados em seu turno.
   Dados iguais: retorna à Série A e avança a soma dos dados (esse é o seu turno, com o efeito da casa de destino).
   Dados diferentes: a tentativa é contada (+1) e ele permanece na casa.
   Na 3ª tentativa sem dados iguais, o jogador é liberado: volta à Série A sem se mover nessa rodada e joga normalmente a partir da seguinte. O contador de tentativas zera.
6. Leilão de Clubes
   Omitido para equipes de 1 integrante. Ao parar nesta casa, um clube aleatório sem proprietário é leiloado (se não houver, nada acontece).
   Participam todos os jogadores não eliminados, em ordem de turno a partir do próximo; quem parou na casa é o último.
   Cada um faz uma única oferta ou passa. A oferta deve ser maior que a maior atual, de pelo menos 50% do valor original e caber no saldo (sem venda forçada).
   Vence a maior oferta: o vencedor paga e vira proprietário. Sem ofertas, o clube continua sem dono. O leilão não conta como visita para a valorização.
7. Sorte / Revés
   O jogador retira a carta do topo da pilha do baralho e executa o efeito imediatamente (Seção 2.5).
   2.4 Pagamentos, venda forçada e falência
   Toda cobrança (devedor → credor, que pode ser o banco ou outro jogador) segue esta regra:
   Se o saldo cobre o valor, debita. O saldo nunca fica negativo.
   Senão, ocorre venda forçada: o devedor vende clubes ao banco, do menor para o maior valor original, por 50% do valor original cada, até cobrir a dívida. Os clubes vendidos voltam a “sem proprietário” (multiplicador 1,0).
   Se mesmo vendendo todos os clubes não cobrir, o jogador está falido: o credor recebe tudo o que ele tinha, o jogador é eliminado e seu patrimônio final é 0.
   No ranking final, eliminados ficam abaixo dos demais, na ordem inversa de eliminação.
   2.5 O Baralho (Pilha)
   Mínimo de 12 cartas: 6 de ganho/avanço e 6 de perda/retrocesso.
   A carta sai do topo (LIFO) e, depois de aplicada, vai para uma pilha de descarte.
   Quando a pilha do baralho esgota, as cartas descartadas são reunidas, embaralhadas com algoritmo próprio (ex.: Fisher-Yates, documentado) e empilhadas novamente, automaticamente.
   Movimento por carta: avanço usa next e retrocesso usa prev, passo a passo. Ao final, o efeito da casa de destino é aplicado, exceto Sorte/Revés (nenhuma nova carta é sorteada). As regras do Início valem para o movimento da carta. “Vá para a Série B” não passa pelo Início.
#
Efeito (valores configuráveis no código)
1
Receba R$ 50.000 do banco por nova negociação de patrocínio
2
Avance 3 casas após uma vitória importante
3
Avance até o Início e receba o patrocínio
4
Todos os outros jogadores não eliminados pagam R$ 10.000 a você
5
Receba R$ 75.000 de bônus por conquistar um título
6
Receba R$ 30.000 por direitos de transmissão
7
Pague R$ 30.000 ao banco por multa da federação
8
Pague R$ 10.000 a cada um dos outros jogadores não eliminados
9
Você foi rebaixado! Vá diretamente para a Série B
10
Volte 3 casas após uma derrota inesperada
11
Pague R$ 40.000 por uma contratação malsucedida
12
Perca 5% do seu patrimônio por problemas financeiros

Equipes de 1 integrante substituem a carta 9 por outra carta de perda.
2.6 Os Jogadores
A estrutura de dados para jogadores é livre, mas justificada na documentação com base nas operações necessárias (inserção, remoção, busca, iteração na ordem de turno).
Atributos mínimos: nome; saldo; posição atual (nó da lista circular); clubes adquiridos; temporadas completas; tentativas de saída da Série B; status (ativo, Série B ou eliminado); voltas pendentes; quantidade de rebaixamentos; total recebido em taxas de mando de campo.
2.7 Histórico de Rodadas (Fila)
Fila de implementação própria (sem java.util.Queue) com as últimas N entradas, N configurável (padrão 10). Cada entrada contém: número da rodada, nome do jogador, dados lançados, casa de destino e efeito aplicado. Quando a fila lota, a entrada mais antiga é descartada automaticamente. Ela deve permitir percorrer sem remover, pois o histórico é exibido a qualquer momento pelo menu.
3. Requisitos Funcionais
   Fase 1 — Configuração
   3.1 Clubes (CRUD): cadastrar (máximo 40), listar, atualizar e remover. Campos: nome, valor de aquisição e taxa de mando base, seguindo o tema da equipe (Anexos). Mínimo de 10 clubes para iniciar.
   3.2 Jogadores (CRUD): cadastrar (máximo 6), listar, atualizar e remover. Mínimo de 2 jogadores para iniciar. A ordem de cadastro define a ordem dos turnos.
   3.3 Configurações da partida (todas configuráveis):
   Configuração
   Padrão
   Saldo inicial dos jogadores
   R$ 1.000.000,00
   Patrocínio por volta completa
   R$ 100.000,00
   Número máximo de rodadas
   60
   Capacidade do histórico (N)
   10

3.4 Validação de entradas: nomes não podem repetir e valores devem ser positivos. Texto no lugar de número ou opção inválida não pode encerrar o programa.
3.5 Recursos de teste (obrigatórios), para demonstrar situações raras e reproduzir os screenshots:
Dados pré-cadastrados: opção de menu para carregar clubes e jogadores de teste.
Semente configurável do gerador de números aleatórios.
Modo de teste: informar manualmente os próximos dados e escolher a carta do topo da pilha.
Modo automático: decisões tomadas pelo sistema (comprar, ofertar no leilão), para chegar ao fim da partida sem digitar cada ação. Sugestão: comprar se o saldo após a compra for maior que 10% do saldo inicial; ofertar 70% do valor original se o saldo permitir.
Fase 2 — Execução
O sistema deve implementar: lançamento de dois dados; movimento nó a nó para frente e para trás; patrocínio e voltas pendentes; compra de clubes; taxas de mando com valorização; Folha Salarial e Premiação de Títulos; Leilão; baralho em pilha com descarte e reabastecimento; Série B com fila; pagamentos com venda forçada e falência (Seção 2.4); histórico em fila.
A cada ação, o sistema deve exibir: quem jogou, dados lançados, casa de destino, o que aconteceu e saldo antes e depois. Quando um jogador é eliminado, seus clubes (se houver) voltam a “sem proprietário”, com multiplicador 1,0. O menu deve permitir jogar o próximo turno, exibir o histórico, exibir o estado do jogo e encerrar a partida.
Fase 3 — Encerramento
O jogo termina ao atingir o máximo de rodadas ou quando restar um único jogador não eliminado.
Relatório final:
Classificação por patrimônio total, gerada por algoritmo de ordenação implementado manualmente (Collections.sort e Arrays.sort não são permitidos aqui).
Temporadas completas de cada jogador.
Quantidade de clubes de cada jogador.
modelos.Clube com a maior taxa de mando cobrada na partida.
modelos.Jogador que mais arrecadou em taxas de mando.
Rebaixamentos de cada jogador (exceto equipes de 1 integrante).
Histórico das últimas N rodadas.
Campeão.
O campeão tem o maior patrimônio total; em empate, vence o de maior saldo. Se restar um único jogador não eliminado, ele é o campeão.
4. Entregáveis
   4.1 Código-fonte
   Projeto Java de console, organizado e comentado, sem bibliotecas externas, compatível com Java 17 ou superior, com README de execução. Entrega em .zip ou link de repositório.
   Proibido nas estruturas centrais: java.util.LinkedList, Stack, Queue, Deque, ArrayDeque, Vector, PriorityQueue e equivalentes.
   Permitido, com justificativa: vetores, ArrayList e Random como apoio, sem substituir as estruturas obrigatórias.
   4.2 Documentação (Markdown ou PDF)
   Texto explicativo intercalado com screenshots do sistema em execução. Prints de código não substituem prints do sistema.
   Regras dos screenshots: legíveis e com o terminal completo, sem recortes; sequências longas podem usar várias imagens do mesmo item (S4a, S4b…); toda imagem tem legenda (sem legenda, não é considerada); o sistema exibe o nome da equipe na tela inicial e os jogadores usam os nomes dos integrantes. Em cada item sobre estrutura, incluir um trecho curto de código em texto (não print) com os métodos principais.
   Itens da documentação:
   Resumo e regras do jogo.
   Estrutura para jogadores e clubes e por que ela é adequada. Screenshots: [S1] cadastro e listagem de jogadores; [S2] cadastro e listagem de clubes, com seus atributos.
   Lista Duplamente Ligada Circular: por que é melhor que lista simples ou vetor para o tabuleiro. Screenshot: [S3] tabuleiro criado, evidenciando a ligação da última casa com a primeira.
   Pilha: LIFO, pilha de descarte, embaralhamento e reabastecimento. Screenshot: [S4] carta de Sorte/Revés (jogador na casa, carta do topo, efeito aplicado e resultado visível).
   Filas: histórico (inclusive o que ocorre quando lota) e rebaixados. Screenshots: [S5] rebaixamento, com a posição na fila; [S6] Série B (permanência, saída por dados iguais ou liberação na 3ª tentativa); [S7] histórico com pelo menos 8 entradas. S5 e S6 dispensados para equipes de 1 integrante.
   Passagem pelo Início: detecção durante o movimento, voltas pendentes e por que retrocessos não pagam. Screenshots: [S8] passagem com patrocínio e saldo atualizado; [S9] retrocesso cruzando o Início sem patrocínio, com mensagem explícita.
   Divisão de tarefas e declaração de uso de IA: o que cada integrante fez, quais ferramentas de IA foram usadas, onde e como o resultado foi verificado.
   Screenshots do funcionamento do jogo:
   [S10] Compra de clube, com confirmação e saldo atualizado.
   [S11] Taxa de mando de campo: cálculo, multiplicador, débito e crédito entre jogadores.
   [S12a, S12b, S12c] Leilão: ativação e clube sorteado; ofertas; resultado. Dispensado para equipes de 1 integrante.
   [S13] Crise financeira: venda forçada e/ou falência, com mensagem de que os clubes voltaram ao banco.
   [S14] Encerramento: relatório completo, classificação, estatísticas e histórico final.
   Screenshots bônus (só se implementados): [S15] Ranking com BST; [S16] Negociação entre gestores; [S17] Empréstimo; [S18] Deque de Undo; [S19] Transfer Ban.
5. Critérios de Avaliação
   Critério
   Peso
   5.1 Implementação das estruturas de dados
   35%
   5.2 Lógica do jogo e consistência de estado
   20%
   5.3 Documentação
   35%
   5.4 Qualidade e organização do código
   5%
   5.5 Interface e jogabilidade
   5%

5.1 (35%): lista circular percorrida nos dois sentidos (12%); pilha com descarte e reabastecimento (10%); filas de histórico e de rebaixados (13%; equipes de 1 integrante são avaliadas apenas na fila do histórico, com o peso integral). Estrutura substituída por implementação pronta da biblioteca zera o subcritério.
5.2 (20%): regras corretas e estado coerente. Os valores dos screenshots serão conferidos (taxas, folha, saldos antes e depois). Erros que se acumulam penalizam o critério (saldo incorreto, clube com dono após falência, jogador na Série B jogando normalmente).
5.3 (35%): clareza das regras, profundidade das justificativas e evidência visual. Texto sem screenshots, ou screenshots sem texto, resultam em nota parcial.
5.4 (5%): organização em classes e pacotes, nomes claros, comentários, ausência de duplicação.
5.5 (5%): menus autoexplicativos, mensagens claras, validação de entradas e relatório final completo.
Observações: projeto que não compila ou não executa tem nota limitada ao que estiver evidenciado na documentação; trabalhos copiados entre equipes têm nota zerada para todas as envolvidas; cada bônus implementado e documentado soma até 0,5 ponto (limite de 10,0).
6. Funcionalidades Bônus
   Estruturas novas (árvore, deque) também devem ser implementadas manualmente.
   Negociação entre gestores: proposta de troca de clubes e/ou dinheiro, aceita ou recusada pelo alvo, com validação prévia de recursos e execução atômica.
   Empréstimo financeiro: clube como garantia rende 50% do valor original; em garantia, não pode ser negociado; a quitação custa 55% do valor original. Documentar a interação com a venda forçada e a falência.
   Ranking com BST: árvore ordenada por patrimônio, reconstruída a cada rodada ou sob demanda; o percurso direita–raiz–esquerda exibe do maior para o menor.
   Deque de Undo: deque próprio com as últimas 3 ações financeiras de cada jogador; uma vez por rodada, o jogador cancela a última, sem causar inconsistência de saldos ou propriedade de clubes.
   Transfer Ban: ao menos uma carta extra no baralho deixa o jogador 2 turnos sem comprar clubes nem ofertar em leilões, com mensagem explícita e registro no histórico.
7. Sugestões de Ligas
   7.1 Clubes do Campeonato Brasileiro
   modelos.Clube
   Preço de aquisição
   Taxa de mando (base)
   Santos
   R$ 200.000,00
   R$ 20.000,00
   Bahia
   R$ 280.000,00
   R$ 28.000,00
   Fortaleza
   R$ 310.000,00
   R$ 31.000,00
   Vasco da Gama
   R$ 350.000,00
   R$ 35.000,00
   Fluminense
   R$ 400.000,00
   R$ 40.000,00
   Botafogo
   R$ 450.000,00
   R$ 45.000,00
   Cruzeiro
   R$ 500.000,00
   R$ 50.000,00
   Atlético Mineiro
   R$ 550.000,00
   R$ 55.000,00
   Grêmio
   R$ 600.000,00
   R$ 60.000,00
   Internacional
   R$ 650.000,00
   R$ 65.000,00
   Corinthians
   R$ 850.000,00
   R$ 85.000,00
   São Paulo
   R$ 900.000,00
   R$ 90.000,00
   Palmeiras
   R$ 950.000,00
   R$ 95.000,00
   Flamengo
   R$ 1.000.000,00
   R$ 100.000,00

7.2 Clubes da Premier League
modelos.Clube
Preço de aquisição
Taxa de mando (base)
Bournemouth
R$ 300.000,00
R$ 30.000,00
Fulham
R$ 400.000,00
R$ 40.000,00
Wolverhampton
R$ 450.000,00
R$ 45.000,00
Everton
R$ 500.000,00
R$ 50.000,00
West Ham
R$ 600.000,00
R$ 60.000,00
Aston Villa
R$ 700.000,00
R$ 70.000,00
Newcastle United
R$ 800.000,00
R$ 80.000,00
Tottenham Hotspur
R$ 1.100.000,00
R$ 110.000,00
Chelsea
R$ 1.200.000,00
R$ 120.000,00
Arsenal
R$ 1.300.000,00
R$ 130.000,00
Liverpool
R$ 1.400.000,00
R$ 140.000,00
Manchester United
R$ 1.500.000,00
R$ 150.000,00
Manchester City
R$ 1.600.000,00
R$ 160.000,00

7.3 Clubes do Campeonato Espanhol (La Liga)
modelos.Clube
Preço de aquisição
Taxa de mando (base)
Getafe
R$ 300.000,00
R$ 30.000,00
Osasuna
R$ 350.000,00
R$ 35.000,00
Celta de Vigo
R$ 400.000,00
R$ 40.000,00
Mallorca
R$ 450.000,00
R$ 45.000,00
Real Betis
R$ 600.000,00
R$ 60.000,00
Valencia
R$ 700.000,00
R$ 70.000,00
Villarreal
R$ 800.000,00
R$ 80.000,00
Athletic Club
R$ 900.000,00
R$ 90.000,00
Real Sociedad
R$ 1.000.000,00
R$ 100.000,00
Sevilla
R$ 1.100.000,00
R$ 110.000,00
Atlético de Madrid
R$ 1.300.000,00
R$ 130.000,00
Barcelona
R$ 1.500.000,00
R$ 150.000,00
Real Madrid
R$ 1.600.000,00
R$ 160.000,00


