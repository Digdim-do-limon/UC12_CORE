# Aula 8 — Operadores e expressões em Java

Nesta aula foram praticados os operadores do Java: contas básicas, comparações que resultam em `true`/`false` e a combinação de condições com operadores lógicos, montando regras simples de negócio da TechStore (estoque, benefício e desconto).

## O que foi estudado

- Operadores aritméticos: `+` (soma), `-` (subtração), `*` (multiplicação), `/` (divisão) e `%` (resto da divisão, usado por exemplo para verificar números pares/ímpares).
- Operadores relacionais: `==` (igual), `!=` (diferente), `>` (maior), `<` (menor), `>=` (maior ou igual) e `<=` (menor ou igual). O resultado de uma comparação é sempre `true` ou `false` (ex.: `idade >= 18`).
- Operadores lógicos: `&&` (E — todas as condições precisam ser verdadeiras), `||` (OU — basta uma ser verdadeira) e `!` (NÃO — inverte o resultado).
- Precedência dos operadores (a ordem em que o Java resolve uma expressão): 1º parênteses `()`, 2º multiplicação/divisão/resto (`*`, `/`, `%`), 3º soma e subtração (`+`, `-`), 4º comparações (`>`, `<`, `>=`, `<=`, `==`, `!=`) e por último os operadores lógicos (`&&`, `||`, `!`). Ex.: `(10 + 5) * 2` dá `30`, mas `10 + 5 * 2` dá `20`.
- Construção de expressões de regra de negócio combinando tudo (ex.: `valorCompra > 1000 && clienteAtivo`).
- Boas práticas: usar parênteses para deixar a expressão clara, separar cálculos complexos em etapas menores, usar nomes significativos e testar cenários diferentes.

## Exercícios

- **Aula8virtual.java** — Atividade 01, Calculadora Simples: soma, subtração, multiplicação e divisão de dois números inteiros.
  - 💡 Como fazer: guarde cada conta numa variável (`int soma = num1 + num2;`) e exiba o resultado. Atenção: divisão de `int` por `int` descarta as casas decimais.
- **Aula8atividade2.java** — Atividade 02, Verificação de Estoque: cria a variável `estoque` e verifica se `estoque > 0`, exibindo o resultado.
  - 💡 Como fazer: uma comparação como `estoque > 0` já produz um `boolean`; dá pra guardar direto: `boolean resultado = estoque > 0;`
- **Aula8atividade3.java** — Atividade 03, Liberação de Benefício: aprova se o cliente está ativo **e** o valor da compra é maior que R$ 1.000.
  - 💡 Como fazer: combine as duas condições com `&&` (E): `clienteAtivo && valorCompra > 1000`. Só dá `true` se os dois lados forem verdadeiros.
- **Aula8desafio.java** — Desafio da Aula, TechStore: decide se o desconto de cliente especial será aprovado (cliente ativo e compra acima de R$ 1.000,00), usando obrigatoriamente variável `double`, variável `boolean`, operador relacional e operador lógico, exibindo o resultado final.
  - 💡 Como fazer: é a mesma ideia da atividade 3 — monte a expressão completa numa variável `boolean` e exiba o resultado final.

## Conceitos-chave

- Operadores aritméticos `+ - * / %`
- Operadores relacionais (`>`, `<`, `>=`, `<=`, `==`, `!=`), sempre com resultado `true`/`false`
- Operadores lógicos `&&` (E), `||` (OU) e `!` (NÃO)
- Precedência: parênteses → `*` `/` `%` → `+` `-` → comparações → lógicos
