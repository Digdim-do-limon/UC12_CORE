# Aula 14 — Cadastro dinâmico com ArrayList (revisão e aprofundamento)

Nesta aula os exercícios de cadastro com `Scanner` e `ArrayList` foram refeitos e ampliados, incluindo cadastro sem quantidade fixa: o usuário digita produtos até escrever "sair".

## Exercícios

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
- `Scanner`, conversões e `ArrayList`
- Laço `while (true)` com `break` para quantidade indefinida
- Comparação de texto com `equalsIgnoreCase`
