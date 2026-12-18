# Aula 18 — Clean Code: organização, legibilidade e refatoração

Nesta aula o foco saiu de "fazer funcionar" para "manter confiável enquanto evolui": o módulo de estoque da TechStore acertava os resultados, mas concentrava regras num método extenso, repetia cálculos e usava nomes que não diziam nada. **Clean Code** aqui é comunicação técnica — nomes com intenção, métodos coesos, sem duplicação de regra — e **refatoração** é melhorar a estrutura interna **sem mudar o comportamento**, provando isso com os mesmos testes antes e depois.

## O que foi estudado

- Qualidade externa (resultado correto para quem usa) x qualidade interna (clareza, facilidade de mudança)
- Nomes que expressam domínio: `calcularTotalPedido()`, `quantidadeEmEstoque`; convenções Java (classes em PascalCase, métodos/variáveis em camelCase, constantes em UPPER_SNAKE_CASE)
- Métodos com uma responsabilidade compreensível e coesa (nem extenso demais, nem picotado demais)
- Duplicação de **regra** como risco; abstração precipitada também é problema
- Condicionais claras, validação com retorno antecipado e polimorfismo no lugar de `if`s por tipo (Aulas 16 e 17)
- Comentários que explicam o porquê, sem repetir o código; README com propósito, execução e decisões
- Refatoração disciplinada: registrar testes, mudar pouco por vez, reexecutar os mesmos casos; `git diff`/`git status` e commits descritivos

## Exercícios de compreensão (teóricos)

1. **Funcionamento correto x facilidade de manutenção:** funcionar é acertar o resultado hoje; ser fácil de manter é outra pessoa (ou você daqui a um mês) conseguir entender e alterar a regra sem quebrar o resto. Um código pode ter o primeiro sem o segundo.
2. **Nomes descritivos reduzem erros:** quem lê entende a intenção sem adivinhar, então mexe no lugar certo. `quantidadeDisponivel` não se confunde com `x`.
3. **Refatoração x alteração funcional:** refatorar muda só a estrutura interna, preservando o comportamento observável; alteração funcional muda o que o sistema faz (regra nova, resultado diferente). Misturar os dois na mesma mudança dificulta saber o que quebrou.
4. **Quando extrair método melhora a coesão:** quando um trecho representa uma regra com nome próprio (ex.: classificar estoque, calcular desconto) ou está repetido. O método extraído pode ser lido, testado e reutilizado sozinho.
5. **Duplicação de regras é risco:** se a regra mudar e só uma cópia for atualizada, o sistema passa a responder diferente dependendo do caminho — erro silencioso e difícil de achar.
6. **Mais métodos podem piorar:** quando a divisão é artificial, o leitor precisa pular entre vários métodos minúsculos para entender um fluxo simples, e surgem dependências ocultas entre eles.
7. **Verificar preservação de comportamento:** registrar casos de teste antes (normal, limite e inválido), refatorar em passos pequenos e executar os **mesmos** casos depois, comparando as saídas. Nesta aula, `EstoqueAntes` e `EstoqueDepois` imprimem exatamente as mesmas linhas.
8. **Comentários não substituem código claro:** comentário que repete a instrução vira ruído e desatualiza; se o nome e a estrutura já dizem a intenção, o comentário só precisa registrar o porquê de uma decisão.

## Exercícios práticos (9 a 23) e atividades integradoras

- **PrecoAntes.java** — Exemplo 13.1 do material (antes): cálculo de desconto com variáveis `x`, `y`, `z` presas no `main`.
  - 💡 Como fazer: este é o ponto de partida — funciona, mas ninguém sabe o que `z` significa sem ler a conta. Guarde o resultado (R$ 180,00) como caso de teste antes de mexer.
- **PrecoDepois.java** — Exemplo 13.1 (depois) + exercícios 9 (renomear variáveis), 10 (renomear método genérico), 13 (extrair cálculo repetido) e 17 (regras parecidas que não devem ser unificadas: desconto promocional x fidelidade).
  - 💡 Como fazer: dê nome à regra — `calcularPrecoComDesconto(precoOriginal, taxaDesconto)` — e confira que o mesmo caso continua dando R$ 180,00. Regras parecidas mas com motivos diferentes ficam em métodos separados, mesmo reutilizando o cálculo base.
- **EstoqueAntes.java** — Desafio intermediário/integradora 17.2 (antes) + exercício 19 (registrar três casos de teste antes de alterar): classificação repetida três vezes, número mágico `5`, nomes genéricos e validação misturada com exibição. Casos registrados: estoque zero, limite mínimo (5), quantidade suficiente (20), venda válida e vendas inválidas.
  - 💡 Como fazer: antes de refatorar qualquer coisa, rode a versão atual e anote as saídas. Sem esse registro, não há como provar que o comportamento foi preservado.
- **EstoqueDepois.java** — Desafio intermediário/integradora 17.2 (depois) + exercícios 11 (constante de negócio `ESTOQUE_MINIMO`), 12 (formatação consistente), 14 (separar validação e exibição), 15 (simplificar condição), 16 (retorno antecipado, exemplo 13.2 do material) e 20 (refatorar e executar os mesmos testes).
  - 💡 Como fazer: uma melhoria por vez — renomear, nomear a constante, extrair `classificarEstoque()` e `podeVender()`, separar quem decide de quem imprime — rodando os mesmos casos a cada passo. A saída final é idêntica à do `EstoqueAntes`.
- **ProdutoRefatorado.java** — Exercício 18 (revisar getters/setters desnecessários): sem `setQuantidadeEmEstoque()` livre; o estoque só muda por `baixarEstoque()`, que valida antes. Também concentra `estaEmEstoqueCritico()` e `valorEmEstoque()`.
  - 💡 Como fazer: pergunte para cada setter "quem deveria poder mudar isso, e com qual regra?". Se existe regra, troque o setter por uma operação de negócio nomeada.
- **CadastroProdutoRefatorado.java** — Atividade integradora 17.1 (revisão de um cadastro): entrada/validação/apresentação separadas em `validarDados()`, `cadastrar()` e `exibirRelatorio()`, com `ArrayList` de produtos e um cadastro inválido de teste recusado.
  - 💡 Como fazer: cada método com uma responsabilidade — validar só confere, cadastrar só adiciona se válido, relatório só imprime. Assim, trocar a entrada por `Scanner` (Aula 14) não obriga a mexer na validação.
- **ModuloEstoqueRefatorado.java** — Desafio avançado (auditoria de qualidade): módulo com classes e collections, cinco melhorias priorizadas, decisão rejeitada documentada e testes de venda. Sem MVC (Aula 19).
  - 💡 Como fazer: priorize pelo impacto (nomes, constante, sem setters livres, responsabilidades, comentários úteis) e registre também o que você decidiu **não** fazer e por quê.
- **Exercícios 21, 22 e 23 (Git e documentação):** comparar versões com `git diff`, criar commit com descrição da refatoração e atualizar o README com decisões e resultados. O README é este arquivo; os comandos de Git devem ser executados ao subir a aula para o repositório (o código original fica preservado no histórico, como pede o desafio intermediário). Sugestão de commit: `Aula 18: refatora modulo de estoque (nomes, constante e extracao de metodos) sem mudar comportamento`.

## Atividade integradora 17.3 — Revisão crítica de código de equipe (análise)

Problemas típicos de uma solução funcional mas difícil de manter, por impacto:

1. **Alto — regra duplicada:** a mesma classificação/cálculo copiado em vários lugares; mudar a regra exige caçar cópias. Correção: extrair método único (como `classificarEstoque()`).
2. **Alto — método extenso com várias responsabilidades:** valida, calcula e imprime junto; impossível testar uma parte só. Correção: separar validação, regra e exibição.
3. **Médio — nomes genéricos e número mágico:** `x`, `processar()`, `5` solto. Correção: nomes do domínio e constante nomeada (`ESTOQUE_MINIMO`).
4. **Médio — setters livres:** qualquer código altera o estado sem regra. Correção: operações de negócio validadas (`baixarEstoque()`).
5. **Baixo — comentários redundantes:** repetem a instrução e desatualizam. Correção: comentar só decisões e restrições.

As mudanças de maior valor (itens 1 a 4) foram implementadas nos arquivos desta aula; a revisão deve ser respeitosa e justificada pelo impacto na manutenção, não por gosto pessoal.

## Desafios

- **Desafio intermediário (obrigatório) — Refatoração do módulo de estoque:** `EstoqueAntes.java` (original, com duas regras de negócio — classificação e permissão de venda — e repetição dos casos) → `EstoqueDepois.java` (refatorado, com cinco melhorias justificadas no topo do arquivo). Mesmos testes antes/depois com saída idêntica. Falta só a parte de Git ao subir: preservar o original no histórico e commitar a refatoração com mensagem descritiva.
  - 💡 Como fazer: registre o comportamento, liste os problemas, aplique no mínimo três melhorias uma por vez e reexecute os mesmos casos. Se a saída mudou sem intenção, não foi só refatoração.
- **Desafio avançado (opcional) — Auditoria de qualidade TechStore:** `ModuloEstoqueRefatorado.java` + `ProdutoRefatorado.java`, com cinco melhorias priorizadas, decisão rejeitada registrada e testes de preservação. Os commits separados por refatoração devem ser feitos ao subir para o GitHub.
  - 💡 Como fazer: analise responsabilidades, nomes, validações, duplicações e acoplamento antes de codar; documente inclusive as decisões rejeitadas.

## Como compilar e executar

Na pasta da aula, sem `package`:

```bash
javac PrecoAntes.java PrecoDepois.java EstoqueAntes.java EstoqueDepois.java ProdutoRefatorado.java CadastroProdutoRefatorado.java ModuloEstoqueRefatorado.java
java PrecoAntes
java PrecoDepois
java EstoqueAntes
java EstoqueDepois
java CadastroProdutoRefatorado
java ModuloEstoqueRefatorado
```

## Testes realizados (antes x depois)

- **Preço:** `PrecoAntes` e `PrecoDepois` imprimem `Preco final: R$ 180.00` para o mesmo caso (200 com 10% de desconto).
- **Estoque (casos registrados no exercício 19):** estoque zero → `SEM ESTOQUE`; limite mínimo 5 → `ESTOQUE CRITICO`; 20 → `ESTOQUE OK`; venda de 3 → `PERMITIDA`; vendas de 25, de 0 e de produto sem estoque → `NEGADA`. `EstoqueAntes` e `EstoqueDepois` produzem exatamente as mesmas 7 linhas.
- **Cadastro:** 3 produtos válidos cadastrados e exibidos; cadastro com preço negativo recusado com aviso.
- **Módulo refatorado:** relatório com contagem de críticos e valor em estoque; venda válida baixa o estoque (20 → 17) e vendas inválidas não alteram nada.

## Conceitos-chave

- Refatoração preserva comportamento; funcionalidade nova é outra mudança
- Nomes com intenção e convenções Java (PascalCase, camelCase, UPPER_SNAKE_CASE)
- Extrair método, constante nomeada, retorno antecipado, separar validação de exibição
- Testes antes/depois e commits pequenos e descritivos
