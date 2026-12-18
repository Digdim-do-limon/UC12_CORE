# Aula 19 — Arquitetura MVC: Model, View, Controller, DAO e Util

Nesta aula o código da TechStore deixou de ficar todo misturado no `main` e passou a ser organizado em **responsabilidades separadas**: o **Model** guarda dados e regras de negócio, a **View** apresenta e recebe informações, o **Controller** coordena cada operação, o **DAO** concentra o acesso aos dados e o **Util** só guarda auxiliares realmente compartilhados. A View ainda é textual (terminal); a interface gráfica Swing vem na Aula 20, reaproveitando o mesmo Model.

## O que foi estudado

- Por que um sistema que "funciona" pode precisar de arquitetura (manutenção, testes e trabalho em equipe)
- MVC: Model (estado e regras), View (entrada e apresentação) e Controller (coordenação do caso de uso)
- Model rico: a regra "estoque nunca fica negativo" mora no `Produto.vender()`, não na tela
- DAO (Data Access Object): concentra salvar/consultar registros; nesta aula, implementação em memória, sem fingir persistência
- Util e o risco de virar "depósito" de regras que não encontraram lugar
- Fluxo e dependências: View coleta → Controller coordena → Model executa a regra → resultado volta para a View
- Organização em pacotes Java (`model`, `view`, `controller`, `dao`) com `package` e `import` correspondentes às pastas

## Como está organizado

Cada parte compilável fica em sua própria subpasta, porque o exemplo introdutório (sem pacotes) e as versões em pacotes têm classes com o mesmo nome (`Produto`, `Main`):

- `01-exemplo-mvc-terminal/` — exemplo executável do PDF e exercícios práticos 9 a 15
- `02-mvc-em-pacotes/` — exercícios 16 a 20, integradora 17.2 e desafio intermediário
- `03-desafio-avancado/` — desafio avançado com catálogo e DAO em memória

## Exercícios de compreensão (1 a 8) — respostas

1. **Por que um sistema funcional pode precisar de arquitetura?** Porque funcionar hoje não garante conseguir mudar amanhã: se a mesma classe lê dados, valida regras, altera cadastros e imprime, qualquer alteração (ex.: nova regra comercial) obriga a mexer no mesmo lugar que cuida da interação, com risco de quebrar o resto. Arquitetura distribui a complexidade em lugares coerentes, facilitando manutenção, testes e trabalho em equipe.
2. **Model, View e Controller no cadastro TechStore:** o Model é o `Produto`/`Cliente` com seus dados e regras (estoque não negativo); a View é a parte que mostra mensagens e coleta informações (nesta aula, o terminal); o Controller recebe a solicitação (ex.: registrar venda), chama o Model e devolve o resultado para a View apresentar.
3. **Por que a View não decide se a venda é válida?** Porque a regra pertence ao domínio. Se cada tela validasse o estoque do seu jeito, as regras ficariam duplicadas e divergentes. Com a regra no Model, qualquer interface (terminal hoje, Swing amanhã) usa a mesma validação.
4. **Papel do DAO e quando ele é necessário:** concentrar as operações de acesso a dados (salvar, consultar, atualizar), isolando os detalhes de armazenamento do resto da aplicação. Ele se justifica quando há registros para guardar/buscar (catálogo, banco de dados); para um único objeto em memória, pode ser exagero. DAO não é sinônimo de Model nem de banco de dados.
5. **Por que nem toda função auxiliar vai para Util?** Porque uma classe `Util` genérica vira depósito de responsabilidades e ninguém sabe onde procurar cada regra. Antes de criar um utilitário, verificar se a operação pertence naturalmente ao Model, ao Controller ou à View. Util é para auxiliares pequenos, de propósito claro e realmente compartilhados (ex.: formatação reutilizável).
6. **O que muda ao trocar terminal por interface gráfica?** Só a View: saem `System.out`/`Scanner`, entram janelas e componentes (Aula 20). Model e regras de negócio continuam os mesmos — esse é o benefício concreto de separar responsabilidades antes de criar telas.
7. **Risco de o Controller concentrar todas as regras:** ele vira uma classe gigante, difícil de testar e manter, e as regras ficam presas ao fluxo de uma tela específica, em vez de protegidas junto dos dados no Model. O Controller deve coordenar, não conter toda a lógica do domínio.
8. **Dependência inadequada e correção:** exemplo — a View alterando diretamente o estoque do produto (ou o Model imprimindo mensagens de terminal). Correção: a View só exibe o que recebe; quem chama `vender()` é o Controller, e quem decide se a venda é válida é o Model.

## Exercícios práticos (9 a 23)

- **9 a 15 — `01-exemplo-mvc-terminal/`** (`Produto.java`, `ProdutoView.java`, `ProdutoController.java`, `Main.java`): Produto encapsulado, regra `vender()` no Model, View textual, Controller com referências ao Model e à View, venda válida (estoque 10 → 7), venda acima do estoque (recusada, estoque continua 7) e comprovação de que a View não altera o estoque.
  - 💡 Como fazer: atributos `private` e só getters expõem os dados; `vender()` retorna `boolean` em vez de imprimir, para o Model não depender do terminal. Compile com `javac Produto.java ProdutoView.java ProdutoController.java Main.java` e rode `java Main`.
- **16 e 17 — `02-mvc-em-pacotes/src/techstore/`**: pacotes `model`, `view` e `controller` criados e classes movidas, com `package`/`import` ajustados.
  - 💡 Como fazer: a declaração `package techstore.model;` precisa corresponder à pasta `src/techstore/model`. Compile a partir de `02-mvc-em-pacotes` com `javac -d out $(find src -name "*.java")` e rode `java -cp out techstore.Main`.
- **18 a 20 — `Cliente.java` (model), `ClienteView.java` (view), `ClienteController.java` (controller)**: cliente encapsulado com validação de nome/e-mail, View de apresentação e Controller de consulta.
  - 💡 Como fazer: repita o mesmo desenho do produto — dado e validação no Model, exibição na View, coordenação no Controller. Não copie regra de negócio para a View.
- **21 — Operação que NÃO deve ir para Util:** a validação de estoque da venda. Ela é regra de negócio do produto, então fica em `Produto.vender()`; jogá-la num `Util` genérico esconderia a regra longe dos dados que ela protege.
  - 💡 Como fazer: pergunte "de quem é esse dado/regra?" — se a resposta é uma entidade (Produto, Cliente), a operação mora no Model dela.
- **22 — Justificativa para uso futuro de DAO:** quando a TechStore guardar vários produtos/clientes e depois persistir em banco (Aula 21), o DAO concentra salvar/consultar num lugar só. Assim, trocar a lista em memória pelo MySQL não exige mexer em View, Controller e Model. Nesta aula ele aparece só no desafio avançado, em memória e sem prometer persistência que ainda não existe.
  - 💡 Como fazer: crie o DAO quando houver registros para acessar; não crie DAO fictício que finja salvar dados.
- **23 — Documentação:** este README registra arquitetura, responsabilidades e como compilar/executar cada parte.

## Atividades integradoras

- **17.1 — Separação de responsabilidades:** a rotina única que lia entrada, validava, alterava dados e imprimia foi reorganizada em Model/View/Controller preservando o comportamento (venda válida baixa o estoque; inválida é recusada sem alterar nada), como mostram `01-exemplo-mvc-terminal/` e `02-mvc-em-pacotes/`, testando casos válidos e inválidos.
  - 💡 Como fazer: primeiro liste as responsabilidades misturadas (ler, validar, alterar, imprimir) e só depois crie as classes/pastas — separar responsabilidades vem antes de separar arquivos.
- **17.2 — Cadastro e consulta:** consulta simples de produto e de cliente em `02-mvc-em-pacotes/`, com Model encapsulado, View textual e Controller de coordenação. Regras de domínio (estoque, validação de e-mail) ficam no Model; formatação da exibição fica na View.
  - 💡 Como fazer: o Controller busca/coordenada e entrega o objeto pronto; a View só formata com getters.
- **17.3 — Revisão de arquitetura (teórica):** a equipe colocou validação de estoque na View e todo o processamento no Controller. Análise: a validação na View duplica a regra em cada tela e permite que outra interface burle a regra; o Controller gigante concentra o domínio e fica difícil de testar. Redistribuição proposta: regra de estoque volta para `Produto.vender()` (Model), Controller apenas coordena a venda e a View apenas apresenta. Benefícios: regra única e testável, troca de interface sem reescrever o domínio. Custos: mais arquivos e disciplina de organização. Riscos: criar pacotes vazios ou um `Util` genérico achando que isso é arquitetura.
  - 💡 Como fazer: para cada trecho de código, pergunte "isso é dado/regra, apresentação ou coordenação?" e mova para a camada correspondente.

## Desafios

- **Desafio intermediário — Módulo MVC TechStore (obrigatório)** — `02-mvc-em-pacotes/`: aplicação textual em pacotes Java que consulta estoque, registra venda válida e recusa venda inválida, com encapsulamento, construtores e validações. Fluxo: `Main` monta Model + View + Controller → Controller coordena → Model aplica a regra → View apresenta.
  - 💡 Como fazer: monte as peças na `Main`, mas não coloque regra nela; ela só cria os objetos e dispara os casos de uso.
- **Desafio avançado — Arquitetura modular TechStore (opcional)** — `03-desafio-avancado/`: catálogo com vários produtos, DAO em memória (`ProdutoDao` + `ProdutoDaoMemoria`, usando `ArrayList`), Collections, tratamento de exceções (produto inexistente) e três cenários de teste na `Main` (consulta, venda válida, vendas inválidas). Uma futura interface Swing reutiliza Model, DAO e Controller trocando só a View textual por janelas, porque nenhuma regra mora na apresentação. Swing não foi implementado aqui, pois é conteúdo da Aula 20.
  - 💡 Como fazer: o DAO guarda e busca registros; o Controller busca pelo nome, chama `vender()` e trata o erro com `try/catch`, avisando pela View sem encerrar o programa.

## Conceitos-chave

- Separar responsabilidades antes de separar arquivos
- Model com regras, View só apresentando, Controller só coordenando
- DAO concentra acesso a dados; Util pequeno e justificado
- Pacotes Java com `package`/`import` correspondentes às pastas
