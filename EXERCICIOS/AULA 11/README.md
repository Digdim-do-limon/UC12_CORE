# Aula 11 — Arrays (vetores)

Nesta aula os dados passaram a ser guardados em arrays: listas de produtos, estoques e valores de pedidos, percorridas com `for` e filtradas com `if`.

## Exercícios

- **Aula11atividade1.java** — Catálogo inicial: cadastra 5 produtos num array de `String` e exibe todos.
  - 💡 Como fazer: crie com `new String[5]` e preencha pelas posições `produtos[0]` até `produtos[4]` — o índice sempre começa em 0. Para exibir, percorra com `for` usando `produtos.length`.
- **Aula11atividade2.java** — Produtos disponíveis: dois arrays paralelos (produtos e estoques); exibe só quem tem estoque maior que zero.
  - 💡 Como fazer: o truque é o mesmo índice `i` valer para os dois arrays: `produtos[i]` combina com `estoque[i]`. Filtre com `if (estoque[i] > 0)`.
- **Aula11atividade3.java** — Frete gratuito: array de valores de pedidos; exibe só os acima de R$ 1.000.
  - 💡 Como fazer: dá pra criar o array já preenchido: `double[] pedidos = {450, 1200, 850, ...};`. Depois é `for` + `if (pedidos[i] > 1000)`.
- **Desafiointermediario.java** — Campanha promocional: exibe produtos com estoque de 10 ou mais e conta quantos foram aprovados.
  - 💡 Como fazer: crie um contador `int totalAprovados = 0;` antes do laço e some `totalAprovados++` dentro do `if`. Exiba o total depois do laço.
- **Desafioavancado.java** — Painel de classificação de estoque: classifica cada produto (sem estoque, reposição urgente, estoque crítico ou normal) e mostra os totais de cada situação.
  - 💡 Como fazer: use `if` / `else if` com faixas (`estoque == 0`, `1 a 4`, `5 a 9`, `10 a 20`) e um contador para cada categoria.

## Conceitos-chave
- Criação e leitura de arrays, índices a partir de 0
- `array.length` para saber o tamanho
- Arrays paralelos e contadores
