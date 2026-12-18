# Arquitetura MVC — Aula 19 (slides complementares)

> ⚠️ **Identificação importante:** apesar dos nomes de arquivo (`1-ARQU_1.PDF`, `2-UMA-_1.PDF`, `3-ARQU_1.PDF`), este material **não é de Arquitetura de Computadores** (não fala de hardware, CPU, memória RAM, barramentos etc.).
>
> São **slides de Arquitetura de Software — padrão MVC** (Model, View, Controller), da **Aula 19 da UC12** (Java desktop), usando o projeto **TechStore** como exemplo. Os PDFs 2 e 3 trazem "AULA 19" / "ARQUITETURA MVC · AULA 19" explicitamente; o PDF 1 é a introdução conceitual da mesma sequência (fala em "referência didática para uma aplicação Java desktop").
>
> Portanto, no repositório este material pertence à **Aula 19**, junto do `PACOTE_DO_ALUNO_-_AULA_19` ("Arquitetura MVC: Model, View, Controller, DAO e Util") — e não a uma pasta separada de outra disciplina.

## O que é cada PDF

| Arquivo | Título / tema real | Páginas | Papel na sequência |
|---|---|---|---|
| `1-ARQU_1.PDF` | **"Arquitetura começa pelas responsabilidades"** | 10 slides | Introdução conceitual: por que separar responsabilidades e o que é MVC |
| `2-UMA-_1.PDF` | **"Uma venda atravessa camadas, mas a regra mora no domínio"** — Arquitetura MVC · Aula 19 | 10 slides | Aprofundamento com o exemplo da venda: Model, View, Controller, DAO e Util |
| `3-ARQU_1.PDF` | **"Arquitetura começa antes das pastas"** — Aula 19 (TechStore) | 10 slides | Síntese aplicada à TechStore: venda de um mouse, erros comuns e benefícios da separação |

Os três se complementam e repetem a mesma mensagem central por ângulos diferentes: **antes de criar pastas/classes, defina quem é responsável pelo quê.**

---

## PDF 1 — Arquitetura começa pelas responsabilidades

**Ideia central:** antes de criar pastas, descubra quem conhece os dados, quem aplica as regras, quem interage com o usuário e quem coordena a operação.

Conceitos-chave:

- **Boa arquitetura distribui a complexidade** — ela organiza partes, responsabilidades e comunicação; **não elimina** a complexidade do negócio, apenas coloca cada tipo de decisão em um lugar coerente.
- **As quatro perguntas que orientam a divisão:**
  1. **Dados** — quem conhece e transforma os dados?
  2. **Domínio** — quem aplica as regras do domínio?
  3. **Interação** — quem interage com o usuário?
  4. **Coordenação** — quem coordena a operação?
- **MVC separa dados, apresentação e coordenação:**
  - **Model** — dados e regras do domínio.
  - **View** — apresenta informações e recebe interações.
  - **Controller** — interpreta solicitações e coordena operações.
- **Fluxo didático:** a View recebe a interação → o Controller interpreta a solicitação → o Model aplica regras e dados → a View apresenta o resultado.
- **Model protege as regras do domínio:** não é só uma estrutura de dados; concentra decisões que precisam continuar válidas independentemente da interface.
- **View apresenta sem assumir o domínio:** mostra e coleta (nesta aula, de forma textual/terminal), sem decidir regras.
- **Controller coordena sem absorver tudo:** traduz a solicitação, chama a operação adequada e encaminha o resultado — sem concentrar todas as regras.
- **MVC é uma referência, não uma receita universal:** o conceito varia conforme a tecnologia e o projeto; o fluxo dos slides é uma referência didática para Java desktop. O critério é manter responsabilidades compreensíveis e coerentes.
- **Da teoria para um sistema real:** ao analisar uma funcionalidade, identifique primeiro dados, regras, interação e coordenação — só depois escolha classes, pacotes e pastas.

## PDF 2 — Uma venda atravessa camadas, mas a regra mora no domínio

**Ideia central:** apresentação, coordenação, negócio e dados têm responsabilidades diferentes; no exemplo da venda, a regra de estoque vive no domínio (Model), não na tela.

Conceitos-chave:

- **Model protege a consistência do negócio:** a entidade `Produto` conhece seu estoque e a operação `vender(quantidade)`; `Cliente` representa quem participa da venda. O `vender()` **valida a quantidade antes de alterar o estado**: com estoque suficiente, faz `estoque -= quantidade`; com quantidade inválida ou estoque insuficiente, a venda é recusada.
- **Regra de negócio não deve ficar espalhada pela interface:** se cada tela valida o estoque de um jeito (ex.: View A: "se estoque > 0, vende"; View B: "se estoque ≥ quantidade, vende"), o sistema duplica regras e abre espaço para inconsistências — duas interpretações para a mesma operação.
- **View apresenta e coleta, sem decidir o negócio:** exibe mensagens e solicita informações (inicialmente pelo terminal), conhece o formato da apresentação, mas **não altera o estoque diretamente nem decide se o produto pode ser vendido**.
- **Controller coordena o caso de uso:** recebe a solicitação, reúne os dados necessários, chama `Produto.vender()` e devolve o resultado. **Coordenar ≠ decidir** — ele não concentra todas as regras do sistema.
- **O mesmo domínio pode atender várias interfaces:** dá para trocar a interface textual por componentes gráficos sem reescrever a regra de venda — *uma regra, várias entradas* (terminal e interface gráfica enviam ao mesmo Controller, que encaminha ao mesmo Model).
- **DAO isola o acesso aos dados:** DAO = *Data Access Object*; concentra salvar, consultar e atualizar registros (ex.: `ProdutoDAO`). Pode começar com implementação simples em memória. **Não é sinônimo de Model nem de banco de dados.** Na Aula 19 o foco é compreender a responsabilidade antes de introduzir JDBC ou MySQL.
- **Util deve ter propósito, não virar depósito:** funções auxiliares de formatação ou conversão podem ser reutilizadas, mas antes de criar um `Util` pergunte: *esta operação pertence naturalmente ao Model, Controller ou View?* Um pacote maior não significa uma arquitetura melhor.
- **Fluxo claro torna o sistema testável:** View coleta → Controller coordena → Model executa a regra → DAO acessa o armazenamento → resultado retorna à View. Direções de dependência compreensíveis evitam que a View altere dados sensíveis, e o Model não depende de mensagens de terminal.
- **Teste a regra onde ela realmente vive:** (1) produto com estoque suficiente deve vender; (2) produto sem quantidade disponível deve recusar; (3) a View apenas apresenta o resultado; (4) o Controller coordena sem duplicar a validação. Responsabilidades bem separadas deixam o código mais fácil de mudar e testar.

## PDF 3 — Arquitetura começa antes das pastas (TechStore)

**Ideia central:** na TechStore, uma venda de mouse revela como distribuir responsabilidades antes de criar classes e pacotes. O problema vem antes da estrutura.

Conceitos-chave:

- **Uma venda envolve várias responsabilidades** (sem concentrar tudo em uma classe só): identificar o produto → consultar o estoque → verificar a disponibilidade → registrar a saída → informar o resultado da venda. Uma venda é um **fluxo de decisões**.
- **As quatro perguntas organizam o raciocínio** e as respostas orientam a arquitetura MVC: quem conhece os dados? quem aplica as regras? quem interage com o usuário? quem coordena a operação?
- **Model — dados e regras do domínio:** `Produto` conhece nome, preço e quantidade em estoque e protege a consistência dos dados. Regra de estoque: **o estoque não deve ficar negativo**. Regras comerciais pertencem ao funcionamento da aplicação, não à tela.
- **View — apresenta e recebe interações:** exibir o produto (e a quantidade disponível), receber a quantidade desejada pelo cliente e exibir o resultado (confirma ou recusa a venda). **A View não decide se a venda é permitida.**
- **Controller — coordena o fluxo:** recebe a solicitação do usuário, aciona o Model (que processa a venda), obtém o resultado e o encaminha à View para exibição. Coordenação não é o mesmo que implementar a regra de estoque.
- **Pastas MVC não garantem boa arquitetura:** o projeto pode *parecer* organizado e continuar com responsabilidades misturadas — ex.: `ProdutoController` concentrando regras de negócio, `ProdutoView` alterando atributos diretamente e `Produto.java` virando apenas variáveis e getters. *Pastas podem esconder a mistura.*
- **O caminho correto vem antes da estrutura:** compreender o problema → identificar operações → definir responsabilidades → determinar a colaboração entre componentes → só então criar classes e pacotes. As pastas devem **refletir** decisões arquiteturais, não substituí-las.
- **Boa separação reduz o impacto das mudanças:**
  - *Regra no domínio:* se o estoque mínimo mudar, a equipe procura a regra no domínio.
  - *Interface evolui:* se a interface textual virar Swing, a apresentação evolui sem reconstruir as regras.
  - *Dependências explícitas:* ficam mais explícitas e administráveis.
  - A arquitetura não elimina dependências: **organiza suas consequências**.
- **Mensagem central da Aula 19:** antes de organizar arquivos, organize responsabilidades — Model: domínio e consistência; View: interação e apresentação; Controller: coordenação do fluxo.

---

## Atividades / exercícios

**Estes 3 PDFs não contêm atividades ou exercícios** — são slides de apresentação/explicação (10 slides cada), sem lista de questões, cálculos ou tarefas práticas. O único trecho em formato de verificação é o slide **"Teste a regra onde ela realmente vive"** do PDF 2 (cenários de teste da regra de venda, listados acima).

> As atividades da Aula 19 (exercícios de compreensão, práticos, integradores e desafios) estão no **Pacote do Aluno da Aula 19**, que é um material separado destes slides — por isso não são reproduzidas aqui.

### 💡 Como estudar este material

1. Para qualquer funcionalidade (ex.: a venda na TechStore), responda primeiro às **quatro perguntas** (dados, regras, interação, coordenação) antes de pensar em classes e pastas.
2. Ao escrever código, confira cada classe: ela está **decidindo regra** (Model), **mostrando/coletando** (View) ou **coordenando** (Controller)? Se estiver fazendo dois papéis, provavelmente há mistura.
3. Desconfie de "organização só de pastas": ter `model/`, `view/` e `controller/` não garante nada se a View altera atributos ou o Controller concentra as regras.

### Perguntas de revisão (respostas-modelo comentadas)

> Estas perguntas foram formuladas a partir do conteúdo dos slides para revisão — **não são atividades retiradas dos PDFs**.

**1. Qual é a diferença entre o papel da View e o do Model na venda de um produto?**
A View apenas exibe o produto/estoque, recebe a quantidade desejada e mostra o resultado; ela não decide se a venda é permitida nem altera o estoque. Quem decide é o Model: `Produto.vender(quantidade)` valida a quantidade e o estoque antes de alterar o estado, recusando a venda se a quantidade for inválida ou o estoque, insuficiente. *(PDFs 2 e 3)*

**2. Por que a regra de estoque não deve ficar na interface?**
Porque, espalhada pelas telas, cada View pode validar de um jeito (ex.: "estoque > 0" numa, "estoque ≥ quantidade" noutra), duplicando a regra e gerando inconsistências. No domínio, a regra é única e vale para qualquer interface — textual ou gráfica. *(PDF 2)*

**3. O que o Controller faz — e o que ele não deve fazer?**
Ele recebe a solicitação, reúne os dados necessários, chama a operação adequada no Model e encaminha o resultado à View. Ele **coordena** o caso de uso, mas não deve absorver/concentrar todas as regras do sistema nem duplicar a validação que já vive no Model. *(PDFs 1, 2 e 3)*

**4. O que é um DAO e ele é a mesma coisa que o Model ou o banco de dados?**
DAO (*Data Access Object*) é o objeto que concentra o acesso aos dados — salvar, consultar e atualizar registros — podendo começar com uma implementação em memória. Não é sinônimo de Model (que guarda dados e regras do domínio) nem de banco de dados (que, na Aula 19, ainda nem entrou: JDBC/MySQL vêm depois). *(PDF 2)*

**5. Ter as pastas `model`, `view` e `controller` garante uma boa arquitetura?**
Não. As pastas podem esconder responsabilidades misturadas — por exemplo, Controller concentrando regras de negócio, View alterando atributos diretamente e Model reduzido a variáveis e getters. As pastas devem refletir decisões de responsabilidade tomadas antes, não substituí-las. *(PDF 3)*

**6. Quais cenários testam a regra de venda "onde ela realmente vive"?**
Produto com estoque suficiente deve vender; produto sem quantidade disponível deve recusar a operação; a View apenas apresenta o resultado; e o Controller coordena sem duplicar a validação. *(PDF 2)*
