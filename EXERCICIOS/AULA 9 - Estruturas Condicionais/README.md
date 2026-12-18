# Aula 9 — Estruturas condicionais em Java (if, else e switch)

Nesta aula o programa passou a tomar decisões: executar um bloco ou outro dependendo de uma condição, inclusive lendo dados digitados pelo usuário com `Scanner`.

## O que foi estudado

- Estrutura `if`: executa um bloco só se a condição for verdadeira.
- Estrutura `if` / `else`: dois caminhos possíveis (verdadeiro ou falso).
- Estrutura `if` / `else if` / `else`: várias faixas de valores, testadas em ordem.
- Estrutura `switch`: escolha entre opções fixas e conhecidas, ideal para menus (conteúdo da aula; nenhuma atividade prática usa `switch` — as atividades usam `if`/`else`).
- Quando usar cada uma: `if`/`else` para duas decisões, `else if` para faixas, `switch` para menus com opções fixas.
- Leitura de dados digitados com `Scanner` (`nextInt`, `nextDouble`).

## Exercícios

- **Aula9exercicio1.java** — Atividade 01, Verificação de Maioridade: lê a idade e diz se a pessoa é maior ou menor de idade.
  - 💡 Como fazer: crie o `Scanner` (`new Scanner(System.in)`), leia com `nextInt()` e teste `if (idade >= 18)`. O `else` cobre todos os outros casos.
- **Aula9atividade2.java** — Atividade 02, Aprovação de Pedido: aprova o pedido se a quantidade pedida couber no estoque.
  - 💡 Como fazer: compare as duas variáveis na condição: `if (pedido <= estoque)`. Pense sempre "o que precisa ser verdade para aprovar?".
- **Aula9atividade3.java** — Atividade 03, Classificação de Cliente: classifica o cliente em Ouro (R$ 5.000 ou mais em compras), Prata (R$ 2.000 ou mais) ou Bronze (demais casos), a partir do valor acumulado guardado numa variável.
  - 💡 Como fazer: use `if` / `else if` / `else` testando do maior valor para o menor. Troque o valor da variável `compras` para testar as três faixas (ex.: 6000 = Ouro, 4500 = Prata, 500 = Bronze).
- **Desafioaula9.java** — Desafio da aula (TechStore): recebe o valor acumulado de compras digitado pelo usuário e classifica o cliente em Ouro (acima de R$ 5.000), Prata (acima de R$ 2.000) ou Bronze.
  - 💡 Como fazer: é a mesma lógica da Atividade 03, mas lendo o valor com `Scanner` e `nextDouble()`. Teste do maior para o menor: se testar o valor menor primeiro, quem é Ouro cairia na faixa errada.

## Conceitos-chave
- `if`, `else if` e `else`
- `switch` para menus com opções fixas
- Leitura de dados com `Scanner` (`nextInt`, `nextDouble`)
- Ordem das condições em faixas de valor
