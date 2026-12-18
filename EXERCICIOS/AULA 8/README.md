# Aula 8 — Operadores aritméticos, relacionais e lógicos

Nesta aula foram praticados os operadores do Java: contas básicas, comparações que resultam em `true`/`false` e a combinação de condições com o operador lógico `&&`.

## Exercícios

- **Aula8virtual.java** — Operadores aritméticos: soma, subtração, multiplicação e divisão de dois números inteiros.
  - 💡 Como fazer: guarde cada conta numa variável (`int soma = num1 + num2;`) e exiba o resultado. Atenção: divisão de `int` por `int` descarta as casas decimais.
- **Aula8atividade2.java** — Operadores relacionais: verifica se o estoque é maior que zero e exibe o resultado.
  - 💡 Como fazer: uma comparação como `estoque > 0` já produz um `boolean`; dá pra guardar direto: `boolean resultado = estoque > 0;`
- **Aula8atividade3.java** — Liberação de Benefício: aprova se o cliente está ativo **e** a compra passa de R$ 1.000.
  - 💡 Como fazer: combine as duas condições com `&&` (E): `clienteAtivo && valorCompra > 1000`. Só dá `true` se os dois lados forem verdadeiros.
- **Aula8desafio.java** — Desafio TechStore: decide se o desconto de cliente especial será aprovado usando `double`, `boolean`, operador relacional e lógico.
  - 💡 Como fazer: é a mesma ideia da atividade 3 — monte a expressão completa numa variável `boolean` e exiba o resultado final.

## Conceitos-chave
- Operadores aritméticos `+ - * /`
- Operadores relacionais (`>`, `<`, `>=`, `<=`, `==`, `!=`)
- Operador lógico `&&` (E)
