# Aula 15 — Introdução à orientação a objetos: classe Produto

Nesta aula começou a orientação a objetos: em vez de variáveis soltas, os dados de um produto passaram a ser agrupados dentro de uma classe.

## Exercícios

- **Produto.java** — Exercício 01: criação da classe `Produto` com os atributos `nome` (String), `preco` (double) e `estoque` (int).
  - 💡 Como fazer: pense na classe como um molde — dentro dela você declara os atributos que todo produto tem, sem dar valor ainda: `String nome; double preco; int estoque;`. Os valores vêm depois, quando forem criados os objetos (ex.: `Produto p = new Produto();` e então `p.nome = "Mouse";`). Nome de classe sempre começa com letra maiúscula e é igual ao nome do arquivo.

## Conceitos-chave
- Classe como molde e atributos
- Diferença entre classe (molde) e objeto (produto concreto criado a partir dela)
