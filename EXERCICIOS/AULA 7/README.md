# Aula 7 — Variáveis e tipos de dados

Nesta aula foram criadas variáveis para guardar informações (cadastro, produto e cliente da TechStore) e exibidas na tela com concatenação de texto.

## Exercícios

- **Aula7atividade1.java** — Cadastro Básico: variáveis de nome, cidade, telefone e idade, exibidas na tela.
  - 💡 Como fazer: escolha o tipo certo para cada dado (`String` para texto, `int` para número inteiro) e junte rótulo + variável com `+`, ex.: `System.out.println("Nome: " + nome);`
- **Aula7atividade2.java** — Loja Virtual: variáveis de um produto (nome, preço, estoque e se está ativo).
  - 💡 Como fazer: preço com casas decimais pede `double`; sim/não pede `boolean` (`true`/`false`). Para mostrar preço com 2 casas, use `String.format("%.2f", preco)`.
- **Aula7desafio.java** — Desafio TechStore: cadastro de cliente com nome, CPF, idade, limite de crédito e cliente ativo, usando `String`, `int`, `double` e `boolean`.
  - 💡 Como fazer: CPF e telefone vão como `String`, mesmo sendo só números, porque têm pontuação e não são usados em cálculo.

## Conceitos-chave
- Declaração de variáveis: `tipo nome = valor;`
- Tipos `String`, `int`, `double` e `boolean`
- Concatenação com `+` e formatação com `String.format`
