# Aula 11 — Vetores (arrays) em Java

Nesta aula os dados passaram a ser guardados em arrays: listas de produtos, estoques e valores de pedidos, percorridas com `for` e filtradas com `if`, sem precisar de uma variável para cada item.

## O que foi estudado

- O que é um vetor (array): vários valores do mesmo tipo numa única estrutura.
- Declaração e criação: `String[] produtos = new String[5];` ou já preenchido, `int[] estoque = {15, 0, 8, 0, 20};`.
- Índices: a primeira posição é sempre o `0` (um array de 5 posições vai de `0` a `4`).
- Percorrer o array com `for` usando `array.length` para saber o tamanho.
- Arrays paralelos: dois arrays ligados pelo mesmo índice (ex.: `produtos[i]` combina com `estoque[i]`).
- Regras de negócio sobre conjuntos de dados: `for` + `if` + contadores para filtrar e contar.

## Exercícios

- **Aula11atividade1.java** — Atividade 01, Catálogo Inicial da TechStore: cadastra 5 produtos (Mouse Gamer, Teclado Mecânico, Headset RGB, Webcam Full HD e Monitor Gamer) num array de `String` e exibe todos.
  - 💡 Como fazer: crie com `new String[5]` e preencha pelas posições `produtos[0]` até `produtos[4]` — o índice sempre começa em 0. Para exibir, percorra com `for` usando `produtos.length`.
- **Aula11atividade2.java** — Atividade 02, Identificação de Produtos Disponíveis: dois arrays paralelos (produtos e estoques 15, 0, 8, 0, 20); exibe só quem tem estoque maior que zero.
  - 💡 Como fazer: o truque é o mesmo índice `i` valer para os dois arrays: `produtos[i]` combina com `estoque[i]`. Filtre com `if (estoque[i] > 0)`.
- **Aula11atividade3.java** — Atividade 03, Análise de Pedidos para Frete Gratuito: array de valores de pedidos (450, 1200, 850, 2000, 650, 1500); exibe só os acima de R$ 1.000, que ganham frete grátis.
  - 💡 Como fazer: dá pra criar o array já preenchido: `double[] pedidos = {450, 1200, 850, 2000, 650, 1500};`. Depois é `for` + `if (pedidos[i] > 1000)`, exibindo o valor encontrado.
- **Desafiointermediario.java** — Desafio Intermediário, Análise de Estoque para Campanha Promocional: exibe os produtos com estoque de 10 ou mais (Mouse, Teclado, Monitor, Headset, Webcam e Notebook, com estoques 15, 8, 12, 4, 20, 7) e informa o total de aprovados.
  - 💡 Como fazer: crie um contador `int totalAprovados = 0;` antes do laço e some `totalAprovados++` dentro do `if (estoques[i] >= 10)`. Exiba o total depois do laço.
- **Desafioavancado.java** — Desafio Avançado, Painel de Classificação de Estoque da TechStore: classifica cada produto (sem estoque, reposição urgente, estoque crítico ou estoque normal) e mostra os totais de cada situação ao final.
  - 💡 Como fazer: use `if` / `else if` com faixas (`estoque == 0`, `1 a 4`, `5 a 9`, `10 a 20`) e um contador para cada categoria, somando dentro do ramo correspondente.

## Conceitos-chave
- Criação e leitura de arrays, índices a partir de 0
- `array.length` para saber o tamanho
- Arrays paralelos e contadores
- `for` + `if` para filtrar conjuntos de dados
