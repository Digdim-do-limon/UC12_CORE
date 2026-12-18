# Aula 13 — ArrayList, LinkedList, Scanner e Conversões de Dados

Nesta aula o cadastro passou a ser dinâmico: os dados são digitados pelo usuário com `Scanner`, convertidos de texto para número e guardados em `ArrayList`/`LinkedList`, que crescem conforme a necessidade (diferente do array, que tem tamanho fixo).

## O que foi estudado

- **Limitações dos arrays** (tamanho fixo, remoção complicada) e o surgimento das **Collections**.
- **ArrayList**: lista dinâmica baseada em array interno; `add`, `get`, `remove`, `size`, `isEmpty`. É a mais usada no dia a dia.
- **LinkedList**: lista de nós encadeados (cada elemento conhece o próximo); `getFirst`, `getLast`, `removeFirst`, `removeLast`. Mais usada em casos específicos, como filas.
- **Scanner**: leitura do teclado com `nextLine()` (texto), `nextInt()` (inteiro), `nextDouble()` (decimal), `nextBoolean()` e `next()`. Cuidado clássico: misturar `nextInt()` com `nextLine()` faz a leitura seguinte ser "pulada" por causa do buffer.
- **Conversões**: implícita (`int` → `double` automático), explícita/casting (`(int) 99.8` vira `99`, descartando a parte decimal) e parse (texto → número com `Integer.parseInt`/`Double.parseDouble`; número → texto com `String.valueOf`).
- **Fluxo completo de entrada**: usuário → Scanner → String → conversão → ArrayList → processamento → relatório.

## Exercícios práticos (20 exercícios, agrupados por bloco)

- **Aula13ExerciciosBloco01Scanner.java** — Exercícios 01 a 05: pedir nome, idade, cidade/profissão, nome de produto e preço de produto, exibindo cada informação.
  - 💡 Como fazer: crie o `Scanner` com `new Scanner(System.in)`. Texto se lê com `nextLine()`, inteiro com `nextInt()` e decimal com `nextDouble()`. Depois de um `nextInt()`, chame um `nextLine()` extra para consumir o Enter que sobrou, senão a próxima leitura de texto vem vazia. Feche com `ler.close()` no fim.
- **Aula13ExerciciosBloco02Conversoes.java** — Exercícios 06 a 10: converter `"25"` para inteiro, `"150.90"` para double, `30` para String, `99.8` para int e um número digitado como texto para inteiro.
  - 💡 Como fazer: texto para número é parse — `Integer.parseInt("25")` e `Double.parseDouble("150.90")` (no código o decimal usa ponto). Número para texto é `String.valueOf(30)`. Double para int é casting: `(int) 99.8` resulta em `99`, porque a parte decimal é descartada, não arredondada.
- **Aula13ExerciciosBloco03ArrayList.java** — Exercícios 11 a 15: criar um `ArrayList` de produtos, adicionar três, exibir todos, exibir a quantidade e remover um produto.
  - 💡 Como fazer: `ArrayList<String> produtos = new ArrayList<>();` — não precisa definir tamanho. Adicione com `add`, percorra com o for especial `for (String produto : produtos)`, conte com `size()` e remova com `remove(1)` (pela posição) ou `remove("Teclado")` (pelo valor).
- **Aula13ExerciciosBloco04LinkedList.java** — Exercícios 16 a 20: criar uma `LinkedList` de cidades, adicionar cinco, exibir a lista, remover uma cidade e exibir a quantidade restante.
  - 💡 Como fazer: o uso é quase igual ao do `ArrayList` (`add`, `remove`, `size`), só muda o import e a criação: `LinkedList<String> cidades = new LinkedList<>();`. De quebra, `getFirst()` e `getLast()` pegam o primeiro e o último elemento.

## Atividades integradoras

- **Aula13atividade1.java** — Atividade 01, Cadastro de Produtos TechStore: lê o nome de 5 produtos com `Scanner` e guarda num `ArrayList<String>`, exibindo todos ao final.
  - 💡 Como fazer: importe `java.util.Scanner` e `java.util.ArrayList`. Leia com `nextLine()` e guarde com `produtos.add(produto)`. Para exibir, o `for` especial ajuda: `for (String produto : produtos)`.
- **Aula13atividade2.java** — Atividade 02, Estoque Inteligente: cadastra nome e quantidade de 5 produtos em dois `ArrayList` paralelos, convertendo a quantidade digitada.
  - 💡 Como fazer: quantidade é número, mas o `nextLine()` devolve texto — converta com `Integer.parseInt(...)`. Para números decimais, `Double.parseDouble(...)`. Ler tudo como texto e converter evita o problema de misturar `nextInt()` com `nextLine()`.
- **Aula3atividade3.java** — Atividade 03, Catálogo Comercial: cadastra nome, preço e estoque de 5 produtos e exibe o relatório. (O nome do arquivo ficou `Aula3atividade3`, sem o "1" do 13 — é a atividade 3 da aula 13 mesmo.)
  - 💡 Como fazer: um `ArrayList` para cada informação (`String`, `Double`, `Integer` — repare que em lista usa-se a classe, não o tipo primitivo) e o mesmo índice `i` ligando os três, com `lista.get(i)` para ler e `lista.size()` para saber quantos itens há.

## Desafios

- **Desafiointermediario.java** — Cadastro Inteligente de Produtos: nome e preço de 5 produtos, com total, maior preço, menor preço e preço médio ao final.
  - 💡 Como fazer: comece maior e menor valendo o primeiro preço (`precos.get(0)`) e compare com cada um no laço. Some todos numa variável e divida por `precos.size()` para a média.
- **Desafioavancado.java** — Catálogo Comercial TechStore: cadastra nome, preço e estoque, classifica por faixa de preço (promoção até R$ 100, normal de R$ 101 a R$ 500, premium acima de R$ 500) e gera relatório com quantidade, preço médio e totais de premium/promoção.
  - 💡 Como fazer: junte tudo — cadastro com conversão, `if`/`else if` para classificar cada preço e contadores para cada faixa, somando os preços no mesmo laço para calcular a média no fim.

## Conceitos-chave
- `Scanner` com `nextLine()` e conversões `Integer.parseInt` / `Double.parseDouble`
- `ArrayList` e `LinkedList`: `add`, `get`, `remove`, `size` e `for` especial (for-each)
- Casting `(int)` descartando a parte decimal
- Relatórios com maior, menor, soma e média
