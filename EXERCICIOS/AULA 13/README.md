# Aula 13 — Scanner, conversões e ArrayList

Nesta aula o cadastro passou a ser dinâmico: os dados são digitados pelo usuário com `Scanner`, convertidos de texto para número e guardados em `ArrayList`, que cresce conforme a necessidade.

## Exercícios

- **Aula13atividade1.java** — Cadastro de produtos: lê o nome de 5 produtos e guarda num `ArrayList<String>`, exibindo todos ao final.
  - 💡 Como fazer: importe `java.util.Scanner` e `java.util.ArrayList`. Leia com `nextLine()` e guarde com `produtos.add(produto)`. Para exibir, o `for` especial ajuda: `for (String produto : produtos)`.
- **Aula13atividade2.java** — Estoque inteligente: cadastra nome e quantidade de 5 produtos em dois `ArrayList` paralelos.
  - 💡 Como fazer: quantidade é número, mas o `nextLine()` devolve texto — converta com `Integer.parseInt(...)`. Para números com vírgula/ponto decimal, `Double.parseDouble(...)`.
- **Aula3atividade3.java** — Catálogo comercial: cadastra nome, preço e estoque de 5 produtos e exibe o relatório.
  - 💡 Como fazer: um `ArrayList` para cada informação (`String`, `Double`, `Integer` — repare que em lista usa-se a classe, não o tipo primitivo) e o mesmo índice `i` ligando os três, com `lista.get(i)` para ler e `lista.size()` para saber quantos itens há.
- **Desafiointermediario.java** — Cadastro inteligente: nome e preço de 5 produtos, com total, maior preço, menor preço e preço médio ao final.
  - 💡 Como fazer: comece maior e menor valendo o primeiro preço (`precos.get(0)`) e compare com cada um no laço. Some todos numa variável e divida por `precos.size()` para a média.
- **Desafioavancado.java** — Catálogo comercial TechStore: cadastra nome, preço e estoque, classifica por faixa de preço (promoção até R$ 100, normal até R$ 500, premium acima) e gera relatório com quantidade, preço médio e totais de premium/promoção.
  - 💡 Como fazer: junte tudo — cadastro com conversão, `if`/`else if` para classificar cada preço e contadores para cada faixa, somando os preços no mesmo laço para calcular a média no fim.

## Conceitos-chave
- `Scanner` com `nextLine()` e conversões `Integer.parseInt` / `Double.parseDouble`
- `ArrayList`: `add`, `get`, `size` e `for` especial (for-each)
- Relatórios com maior, menor, soma e média
