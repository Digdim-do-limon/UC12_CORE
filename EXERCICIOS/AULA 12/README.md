# Aula 12 — Métodos e matrizes

Nesta aula o código foi organizado em métodos reutilizáveis (com parâmetros e retorno) e apareceram as matrizes, representando o mapa de ocupação do depósito da TechStore.

## Exercícios

- **Aula12atividade1.java** — Biblioteca de métodos: cria `exibirBoasVindas()`, `exibirNomeEmpresa()` e `exibirVersaoSistema()`, chamados a partir do `main`.
  - 💡 Como fazer: método sem retorno é `public static void nome() { ... }`, fora do `main` mas dentro da classe. Para usar, basta chamar `nome();` dentro do `main`.
- **Aula12atividade2.java** — Análise de produtos em promoção: método `analisarProdutos()` recebe os arrays de produtos e estoques e exibe só os disponíveis.
  - 💡 Como fazer: declare os parâmetros entre parênteses com tipo e nome: `analisarProdutos(String[] produtos, int[] estoques)`. Na chamada, passe as variáveis na mesma ordem.
- **Aula12atividade3.java** — Mapeamento do depósito: matriz 3x3 com `L` (livre) e `O` (ocupado), exibida pelo método `exibirDeposito()`.
  - 💡 Como fazer: matriz é um array de arrays: `char[][] deposito = {{'L','O','L'}, ...};`. Para exibir, use `for` dentro de `for` — o de fora anda nas linhas, o de dentro nas colunas. Use `print` (sem pular linha) dentro e um `println()` vazio no fim de cada linha.
- **Desafiointermediario.java** — Mapa de ocupação 4x4 do centro de distribuição, exibido por método.
  - 💡 Como fazer: mesma estrutura da atividade 3, só muda o tamanho da matriz. Repare como o método de exibição funciona igual para 3x3 ou 4x4 usando `.length`.
- **Desafioavancado.java** — Painel gerencial de ocupação: exibe o mapa, conta posições livres e ocupadas, calcula o percentual de ocupação e mostra o resumo, com métodos separados para cada tarefa.
  - 💡 Como fazer: método que devolve valor declara o tipo no lugar do `void` (ex.: `public static int contarLivres(...)`) e termina com `return`. Guarde o resultado numa variável: `int livres = contarLivres(deposito);`. Percentual = ocupadas × 100 ÷ total de posições.

## Conceitos-chave
- Criação e chamada de métodos, parâmetros e retorno
- Matrizes (`char[][]`) e `for` aninhado
- Modularização: cada método com uma responsabilidade
