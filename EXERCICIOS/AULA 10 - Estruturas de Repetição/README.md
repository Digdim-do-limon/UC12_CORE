# Aula 10 — Estruturas de repetição em Java (for, while e do-while)

Nesta aula o programa passou a automatizar tarefas repetitivas da TechStore — gerar etiquetas, organizar lotes e processar pedidos — combinando laços de repetição com `if` e o operador de resto `%`.

## O que foi estudado

- Estrutura `for`: repetir um bloco quando já se sabe quantas vezes (inicialização, condição e incremento na mesma linha).
- Estrutura `while`: repetir enquanto a condição for verdadeira, quando não se sabe o número de repetições (ex.: menus).
- Estrutura `do-while`: executa o bloco pelo menos uma vez e só depois testa a condição (ex.: validações repetidas).
- Contadores (contar ocorrências, ex.: `contador++`) e acumuladores (somar valores, ex.: `total = total + valor`).
- Integração de repetição com condicional: `for` + `if` + operador `%` (resto da divisão) para detectar múltiplos e números pares.
- Formatação de saída com `printf` (ex.: número com zeros à esquerda).
- Cuidado com loop infinito: toda repetição precisa de uma condição de parada.

> Nas atividades práticas desta aula o laço usado é o `for`; `while` e `do-while` foram vistos na teoria.

## Exercícios

- **Aula10atividade1.java** — Atividade 01, Organização de Novo Setor de Armazenamento: exibe PRATELEIRA 1 até PRATELEIRA 15 para identificar as posições do novo corredor.
  - 💡 Como fazer: `for (int i = 1; i <= 15; i++)` — começa em 1, repete enquanto `i <= 15` e soma 1 a cada volta. Exiba usando o próprio contador `i`.
- **Aula10atividade2.java** — Atividade 02, Identificação de Lotes de Recebimento: etiquetas MONITOR-001 a MONITOR-025, avisando "LOTE CONCLUÍDO" a cada 5 monitores conferidos.
  - 💡 Como fazer: para formatar o número com zeros, use `System.out.printf("MONITOR-%03d%n", i)`. Para detectar múltiplos de 5, teste `if (i % 5 == 0)` — o `%` dá o resto da divisão.
- **Aula10atividade3.java** — Atividade 03, Análise de Pedidos Aprovados para Expedição: analisa os pedidos de 1 a 20 e exibe só os de numeração par, que foram aprovados.
  - 💡 Como fazer: número par é o que tem resto 0 ao dividir por 2: `if (i % 2 == 0)`. Só exiba dentro do `if`; os ímpares são simplesmente ignorados.
- **Desafioaula10.java** — Desafio Integrador, Processamento de Recebimento de Notebooks: gera 50 etiquetas (NOTEBOOK-001 a NOTEBOOK-050), avisa "LOTE N FINALIZADO" a cada 10 equipamentos e, ao final, exibe o total processado e a mensagem de conclusão.
  - 💡 Como fazer: junte as ideias anteriores — `for` até 50, `printf` com `%03d` para a etiqueta, `if (i % 10 == 0)` para fechar o lote (o número do lote é `i / 10`) e as mensagens de total/conclusão depois do laço, fora dele.

## Conceitos-chave
- Laço `for` com contador (e a diferença para `while` e `do-while`)
- Operador `%` (resto) para múltiplos e pares
- Contadores e acumuladores
- Formatação de saída com `printf`
