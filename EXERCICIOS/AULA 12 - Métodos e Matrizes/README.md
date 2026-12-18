# Aula 12 — Métodos, parâmetros, modularização e matrizes bidimensionais

Nesta aula o código foi organizado em métodos reutilizáveis (com parâmetros e retorno) e apareceram as matrizes, representando o mapa de ocupação do depósito da TechStore em linhas e colunas.

## O que foi estudado

- O que são métodos: blocos de código com uma tarefa específica, que evitam repetição e organizam o programa.
- Criação e chamada de métodos: `public static void nome() { ... }`, fora do `main` mas dentro da classe; para usar, basta chamar `nome();`.
- Métodos com parâmetros: enviar dados para o método (ex.: `exibirProduto(String produto)`), inclusive arrays e matrizes inteiros.
- Métodos com retorno: devolver um resultado com `return`, declarando o tipo no lugar do `void` (ex.: `public static int somar(...)`).
- Modularização: dividir o programa em pequenas responsabilidades (validar, calcular, exibir), em vez de um `main` gigante.
- Matrizes bidimensionais: dados em linhas e colunas (ex.: `char[][] deposito`), acessados por dois índices, `deposito[linha][coluna]`.
- Percorrer matrizes com `for` aninhado: o laço de fora anda nas linhas, o de dentro nas colunas, usando `.length`.
- Integrar métodos e matrizes: um método recebe a matriz por parâmetro e processa/exibe a estrutura.

## Exercícios

- **Aula12atividade1.java** — Atividade 01, Biblioteca de Métodos da TechStore: cria `exibirBoasVindas()`, `exibirNomeEmpresa()` e `exibirVersaoSistema()`, todos chamados a partir do `main`.
  - 💡 Como fazer: método sem retorno é `public static void nome() { ... }`, fora do `main` mas dentro da classe. Para usar, basta chamar `nome();` dentro do `main`.
- **Aula12atividade2.java** — Atividade 02, Análise de Produtos em Promoção: o método `analisarProdutos()` recebe os arrays de produtos e estoques e exibe só os itens com estoque maior que zero.
  - 💡 Como fazer: declare os parâmetros entre parênteses com tipo e nome: `analisarProdutos(String[] produtos, int[] estoques)`. Na chamada, passe as variáveis na mesma ordem.
- **Aula12atividade3.java** — Atividade 03, Mapeamento do Depósito: matriz 3x3 (três corredores com três posições) com `L` (livre) e `O` (ocupado), exibida pelo método `exibirDeposito()`.
  - 💡 Como fazer: matriz é um array de arrays: `char[][] deposito = {{'L','O','L'}, ...};`. Para exibir, use `for` dentro de `for` — o de fora anda nas linhas, o de dentro nas colunas. Use `print` (sem pular linha) dentro e um `println()` vazio no fim de cada linha.
- **Desafiointermediario.java** — Desafio Intermediário, Mapa de Ocupação do Centro de Distribuição: matriz 4x4 com `L`/`O`, exibida por um método com `for` aninhado.
  - 💡 Como fazer: mesma estrutura da Atividade 03, só muda o tamanho da matriz. Repare como o método de exibição funciona igual para 3x3 ou 4x4 usando `.length`.
- **Desafioavancado.java** — Desafio Avançado, Painel Gerencial de Ocupação do Depósito: exibe o mapa 4x4, conta posições livres e ocupadas, calcula o percentual de ocupação e mostra o resumo, com métodos separados para cada tarefa (`exibirDeposito()`, `contarLivres()`, `contarOcupadas()` e `exibirResumo()`).
  - 💡 Como fazer: método que devolve valor declara o tipo no lugar do `void` (ex.: `public static int contarLivres(...)`) e termina com `return`. Guarde o resultado numa variável: `int livres = contarLivres(deposito);`. Percentual = ocupadas × 100 ÷ total de posições.

## Conceitos-chave
- Criação e chamada de métodos, parâmetros e retorno
- Matrizes (`char[][]`) e `for` aninhado
- Modularização: cada método com uma responsabilidade
