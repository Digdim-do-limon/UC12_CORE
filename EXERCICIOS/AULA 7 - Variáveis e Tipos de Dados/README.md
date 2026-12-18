# Aula 7 — Variáveis, constantes e tipos de dados em Java

Nesta aula foram criadas variáveis para guardar informações (cadastro, produto e cliente da TechStore) e exibidas na tela com concatenação de texto, escolhendo o tipo de dado certo para cada informação.

## O que foi estudado

- O que é uma variável: um espaço na memória para armazenar uma informação durante a execução do programa. Estrutura: `tipo nomeDaVariavel = valor;` (ex.: `int idade = 20;`).
- Tipos primitivos: `byte`, `short`, `int` e `long` (números inteiros, do menor para o maior), `float` e `double` (números com casas decimais), `char` (um único caractere, entre aspas simples: `'A'`) e `boolean` (verdadeiro ou falso: `true`/`false`).
- Tipo `String`: não é primitivo, mas é o usado para guardar textos (nome, endereço, e-mail, cidade, descrição de produtos), sempre entre aspas duplas.
- Constantes: valores que não podem mudar durante o programa, declarados com `final` (ex.: `final double PI = 3.14159;`).
- Boas práticas de nomenclatura: nomes claros e significativos no padrão **camelCase** (`nomeCliente`, `valorTotal`, `limiteCredito`), evitando nomes como `a`, `x` ou `n1`.

## Exercícios

- **Aula7atividade1.java** — Atividade 1, Cadastro Básico: variáveis de nome, cidade, telefone e idade, exibidas na tela.
  - 💡 Como fazer: escolha o tipo certo para cada dado (`String` para texto, `int` para número inteiro) e junte rótulo + variável com `+`, ex.: `System.out.println("Nome: " + nome);`
- **Aula7atividade2.java** — Atividade 2, Loja Virtual: variáveis de um produto (nome, preço, quantidade em estoque e se está ativo).
  - 💡 Como fazer: preço com casas decimais pede `double`; sim/não pede `boolean` (`true`/`false`). Para mostrar preço com 2 casas, use `String.format("%.2f", preco)`.
- **Atividade 3 — Análise de Tipos** *(teórica, sem arquivo `.java`)*: identificar o tipo mais adequado para cada informação. Respostas da tabela do material: **CPF → `String`**, **quantidade de produtos → `int`**, **valor do pedido → `double`**, **situação do pedido → `boolean`** e **inicial do cliente → `char`**.
  - 💡 Como fazer: pergunte o que o dado é: texto ou código com pontuação (CPF) vai de `String`; contagem inteira vai de `int`; dinheiro/valor com centavos vai de `double`; sim/não ou ligado/desligado vai de `boolean`; e uma letra só vai de `char` (entre aspas simples).
- **Aula7desafio.java** — Desafio da Aula, TechStore: cadastro de cliente com nome, CPF, idade, limite de crédito e cliente ativo, usando obrigatoriamente `String`, `int`, `double` e `boolean` e exibindo tudo com `System.out.println()`.
  - 💡 Como fazer: CPF e telefone vão como `String`, mesmo sendo só números, porque têm pontuação e não são usados em cálculo.

## Conceitos-chave

- Declaração de variáveis: `tipo nome = valor;`
- Tipos primitivos (`int`, `double`, `char`, `boolean` etc.) e `String` para textos
- Constantes com `final`
- Nomes em camelCase, claros e significativos
- Concatenação com `+` e formatação com `String.format`
