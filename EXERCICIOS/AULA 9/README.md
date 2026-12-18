# Aula 9 — Estruturas condicionais (if, else if, else)

Nesta aula o programa passou a tomar decisões: executar um bloco ou outro dependendo de uma condição, inclusive lendo dados digitados pelo usuário com `Scanner`.

## Exercícios

- **Aula9exercicio1.java** — Verificação de Maioridade: lê a idade e diz se a pessoa é maior ou menor de idade.
  - 💡 Como fazer: crie o `Scanner` (`new Scanner(System.in)`), leia com `nextInt()` e teste `if (idade >= 18)`. O `else` cobre todos os outros casos.
- **Aula9atividade2.java** — Aprovação de Pedido: aprova o pedido se a quantidade pedida couber no estoque.
  - 💡 Como fazer: compare as duas variáveis na condição: `if (pedido <= estoque)`. Pense sempre "o que precisa ser verdade para aprovar?".
- **Desafioaula9.java** — Desafio TechStore: classifica o cliente em Ouro (acima de R$ 5.000), Prata (acima de R$ 2.000) ou Bronze pelo valor acumulado de compras.
  - 💡 Como fazer: teste do maior para o menor com `if` / `else if` / `else`. Se testar o valor menor primeiro, quem é Ouro cairia na faixa errada.

## Conceitos-chave
- `if`, `else if` e `else`
- Leitura de dados com `Scanner` (`nextInt`, `nextDouble`)
- Ordem das condições em faixas de valor
