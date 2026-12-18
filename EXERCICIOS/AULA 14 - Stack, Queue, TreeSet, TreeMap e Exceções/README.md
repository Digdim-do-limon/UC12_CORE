# Aula 14 — Stack, Queue, TreeSet, TreeMap e Tratamento de Exceções

Nesta aula entraram as estruturas de dados especializadas — para quando a ordem dos dados importa ou não pode haver repetição — e o tratamento de exceções, para o programa não encerrar quando o usuário digita algo inválido.

## O que foi estudado

- **Queue (fila)**: modelo **FIFO** (*First In, First Out*) — o primeiro a entrar é o primeiro a sair, igual à fila do supermercado. Usos: atendimento ao cliente, impressão, processamento de pedidos, suporte. Criada com `Queue<String> fila = new LinkedList<>();`, entra com `add()` e atende com `poll()` (remove e devolve quem está na frente).
- **Stack (pilha)**: modelo **LIFO** (*Last In, First Out*) — o último a entrar é o primeiro a sair, igual a uma pilha de livros. Usos: histórico de navegação, desfazer/refazer (Ctrl+Z). Entra com `push()`, olha o topo com `peek()` e remove o topo com `pop()`.
- **TreeSet**: coleção que mantém os itens **ordenados automaticamente** e **sem duplicidades** (adicionar repetido é ignorado). Usos: catálogo de produtos, categorias, cidades, fabricantes.
- **TreeMap**: estrutura de **chave → valor** ordenada pela chave (ex.: `101 → Mouse`, `102 → Teclado`). Insere com `put(chave, valor)` e consulta com `get(chave)`. Usos: cadastro de produtos por código, tabela de preços, estoque. (Nesta aula o TreeMap foi conteúdo teórico; os exercícios práticos foram de Queue, Stack, TreeSet e exceções.)
- **Exceções**: erros durante a execução (ex.: digitar "ABC" onde se espera número). Sem tratamento o programa encerra; com `try`/`catch` ele avisa e continua, e o `finally` sempre executa. Exceções da aula: `NumberFormatException` (erro de conversão), `InputMismatchException` (entrada incompatível) e `IndexOutOfBoundsException` (posição inexistente). Isso é a **programação defensiva**: não é evitar o erro, é tratar o erro direito.

## Exercícios práticos (25 exercícios, agrupados por bloco)

- **Aula14ExerciciosBloco01Queue.java** — Exercícios 01 a 05: adicionar um cliente na fila, adicionar mais três, exibir a fila, atender um cliente e exibir a fila novamente.
  - 💡 Como fazer: `Queue<String> fila = new LinkedList<>();` (importe `java.util.Queue` e `java.util.LinkedList`). Cliente entra com `fila.add("Ana")` e é atendido com `fila.poll()`, que remove e devolve quem está na frente.
- **Aula14ExerciciosBloco02Stack.java** — Exercícios 06 a 10: registrar uma operação, registrar cinco no total, exibir o topo, remover o topo e exibir a pilha atual.
  - 💡 Como fazer: `Stack<String> historico = new Stack<>();`. Registre com `push(...)`, veja o topo sem remover com `peek()` e remova o topo com `pop()` — sai sempre a última operação registrada.
- **Aula14ExerciciosBloco03TreeSet.java** — Exercícios 11 a 15: cadastrar produtos repetidos, exibir o resultado, verificar a ordenação, adicionar novos produtos e exibir a quantidade.
  - 💡 Como fazer: `TreeSet<String> produtos = new TreeSet<>();` e `add` normalmente. Mesmo cadastrando fora de ordem e com repetidos, a exibição sai ordenada e sem duplicidades, e o `size()` conta só os únicos.
- **Aula14ExerciciosBloco04Excecoes.java** — Exercícios 16 a 20: converter `"100"`, tentar converter `"ABC"`, criar try/catch, solicitar número via Scanner e exibir mensagem amigável em caso de erro.
  - 💡 Como fazer: coloque a conversão dentro do `try { ... }` e a mensagem de erro no `catch (Exception e) { ... }`. O `finally` roda sempre. Para o usuário, mostre uma mensagem amigável ("Valor inválido. Digite apenas números") em vez do erro técnico.
- **Aula14ExerciciosBloco05Integracao.java** — Exercícios 21 a 25: fila de atendimento, histórico de ações, lista única de produtos, conversões seguras e menu simples, tudo junto num programa só.
  - 💡 Como fazer: crie as três estruturas (`Queue`, `Stack`, `TreeSet`) e um `while` com menu. A opção do menu é lida como texto e convertida dentro de try/catch — se o usuário digitar letra, o programa avisa e volta ao menu sem quebrar.

## Atividades integradoras

- **Aula14AtividadeFilaDeAtendimento.java** — Atividade 01, Fila de Atendimento TechStore: cadastrar clientes (até digitar "sair"), exibir a fila e atender um a um na ordem de chegada.
  - 💡 Como fazer: cadastro com `while (true)` + `break` quando o nome for "sair" (compare com `equalsIgnoreCase`, nunca com `==`), guardando na `Queue`. Para atender, repita `fila.poll()` enquanto `!fila.isEmpty()`.
- **Aula14AtividadeHistoricoDeOperacoes.java** — Atividade 02, Histórico de Operações: registrar Login, Cadastro, Exclusão e Alteração numa `Stack`, mostrar a operação mais recente e desfazer a última.
  - 💡 Como fazer: cada operação entra com `push`. A mais recente é o topo (`peek()`), e desfazer é `pop()`. É o mesmo princípio do Ctrl+Z.
- **Aula14AtividadeCatalogoSemDuplicidades.java** — Atividade 03, Catálogo sem Duplicidades: cadastrar produtos (até "sair") num `TreeSet`, eliminando duplicidades e exibindo ordenados.
  - 💡 Como fazer: o `add` do TreeSet devolve `false` se o produto já existir — dá para avisar o usuário na hora: `boolean adicionou = catalogo.add(produto);`. A exibição já sai em ordem alfabética.

## Desafios

- **Aula14DesafioIntermediarioSistemaDeAtendimento.java** — Sistema de Atendimento TechStore: menu para cadastrar clientes, exibir a fila, atender cliente e ver a fila atualizada, usando Queue, Scanner, repetições e condicionais.
  - 💡 Como fazer: menu em `while` com a opção convertida em try/catch. Cadastrar é `fila.add(...)`, atender é `fila.poll()` — sempre conferindo antes se a fila não está vazia (`fila.isEmpty()`).
- **Aula14DesafioAvancadoCentralOperacional.java** — Central Operacional TechStore: junta Queue (atendimento), Stack (histórico), TreeSet (catálogo) e tratamento de exceções no menu do material: 1-Adicionar Cliente, 2-Atender Cliente, 3-Registrar Operação, 4-Mostrar Histórico, 5-Mostrar Produtos, 0-Sair.
  - 💡 Como fazer: uma estrutura para cada responsabilidade e cada ação do menu também registrada no histórico com `push`. A leitura da opção vai dentro de try/catch para o sistema não quebrar com entrada inválida.

## Revisão da aula 13 (arquivos que já estavam nesta pasta)

Estes arquivos são a revisão/aprofundamento do cadastro dinâmico da aula 13 (Scanner + ArrayList, inclusive cadastro até digitar "sair") e foram mantidos como estavam:

- **Aula14atividade1.java** — Cadastro de produtos: lê 5 nomes com `Scanner` e guarda em `ArrayList<String>`.
  - 💡 Como fazer: `for` de 5 voltas lendo com `nextLine()` e guardando com `add`. Feche o `Scanner` no fim com `ler.close()`.
- **Aula14atividade2.java** — Estoque inteligente: nome e quantidade de 5 produtos em listas paralelas, com conversão do valor digitado.
  - 💡 Como fazer: leia tudo como texto com `nextLine()` e converta a quantidade com `Integer.parseInt`. Isso evita o problema de misturar `nextInt()` com `nextLine()`, que costuma pular a leitura seguinte.
- **Aula14atividade3.java** — Catálogo comercial: nome, preço e estoque de 5 produtos, exibidos com preço formatado.
  - 💡 Como fazer: três `ArrayList` paralelos e `String.format("%.2f", preco)` na exibição para o preço sair sempre com duas casas decimais.
- **Aula14desafiointermediario.java** — Cadastro inteligente: cadastra nome e preço até o usuário digitar "sair" e mostra total, maior, menor e preço médio.
  - 💡 Como fazer: quando não se sabe quantos itens virão, troque o `for` por `while (true)` e saia com `break` quando o nome for "sair" — compare texto com `equalsIgnoreCase("sair")`, nunca com `==`.
- **Aula14desafioavancado.java** — Mini sistema comercial: cadastro até "sair" com nome, preço e estoque, classificação por faixa de preço e relatório com quantidade, preço médio e totais de premium/promoção.
  - 💡 Como fazer: combine o laço `while` com a classificação por faixas e os contadores. Antes de calcular a média, confira se cadastrou pelo menos um produto (`nomes.size() > 0`) para não dividir por zero.

## Conceitos-chave
- Queue/FIFO: `add` e `poll` · Stack/LIFO: `push`, `peek` e `pop`
- TreeSet ordenado e sem repetidos · TreeMap chave → valor (`put`/`get`)
- `try`/`catch`/`finally` e programação defensiva
- Menu com `while` e conversão segura da opção
