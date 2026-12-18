# Aula 10 — Estrutura de repetição FOR

Nesta aula foi praticado o laço `for` para repetir tarefas de contagem e etiquetagem da TechStore, combinando com `if` e o operador de resto `%`.

## Exercícios

- **Aula10atividade1.java** — Organização do setor de armazenamento: exibe PRATELEIRA 1 até PRATELEIRA 15.
  - 💡 Como fazer: `for (int i = 1; i <= 15; i++)` — começa em 1, repete enquanto `i <= 15` e soma 1 a cada volta. Exiba usando o próprio contador `i`.
- **Aula10atividade2.java** — Identificação de lotes: etiquetas MONITOR-001 a MONITOR-025, avisando "LOTE CONCLUÍDO" a cada 5.
  - 💡 Como fazer: para formatar o número com zeros, use `System.out.printf("MONITOR-%03d%n", i)`. Para detectar múltiplos de 5, teste `if (i % 5 == 0)` — o `%` dá o resto da divisão.
- **Aula10atividade3.java** — Pedidos aprovados para expedição: de 1 a 20, exibe só os pedidos pares.
  - 💡 Como fazer: número par é o que tem resto 0 ao dividir por 2: `if (i % 2 == 0)`. Só exiba dentro do `if`.
- **Desafioaula10.java** — Desafio integrador: processa 50 notebooks com etiquetas, aviso a cada lote de 10 e total ao final.
  - 💡 Como fazer: junte as ideias anteriores — `for` até 50, `if (i % 10 == 0)` para fechar o lote (o número do lote é `i / 10`) e as mensagens de conclusão depois do laço, fora dele.

## Conceitos-chave
- Laço `for` com contador
- Operador `%` (resto) para múltiplos e pares
- Formatação de saída com `printf`
