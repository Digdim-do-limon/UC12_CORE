# Aula 15 — Classes, Objetos e Encapsulamento

Nesta aula começou a Programação Orientada a Objetos (POO): em vez de variáveis e listas soltas (um `ArrayList` de nomes, outro de preços, outro de estoques...), os dados de cada elemento do sistema passam a ficar agrupados dentro de objetos que representam coisas do mundo real — produto, cliente, pedido.

## O que foi estudado

- **Por que a POO surgiu**: com centenas/milhares de produtos, clientes e pedidos, dados espalhados em variáveis e listas paralelas viram duplicação, erro e dificuldade de manutenção. A POO organiza o sistema como um conjunto de objetos.
- **Classe**: o molde/planta (ex.: a planta de uma casa). Define como os objetos serão construídos, mas ainda não é um item concreto. Nome de classe começa com letra maiúscula e é igual ao nome do arquivo.
- **Objeto**: a instância concreta da classe (ex.: "Mouse Gamer" é um objeto da classe `Produto`; "João Silva" é um objeto da classe `Cliente`). Cada objeto tem seus próprios valores.
- **Atributos**: as características do objeto (`nome`, `preco`, `estoque`). **Métodos**: os comportamentos/ações (`vender()`, `reporEstoque()`, `exibirInformacoes()`). Dados e comportamentos ficam juntos na classe.
- **Encapsulamento**: proteger os dados do objeto com atributos `private`, liberando o acesso só por métodos públicos — igual ao caixa eletrônico, em que você deposita/saca/consulta sem acessar o banco de dados direto. Benefícios: proteção, menos alterações indevidas, segurança, manutenção e organização.
- **Getters e setters**: `getNome()` lê o atributo encapsulado; `setNome(...)` altera. Dentro do setter, `this.nome = nome;` diferencia o atributo (`this.nome`) do parâmetro (`nome`).
- **Construtores**: métodos especiais chamados na criação do objeto (`new Cliente(...)`), para o objeto já "nascer" com os dados preenchidos e corretos.
- **Modelagem da TechStore**: `Produto` (nome, preço, estoque, categoria), `Cliente` (nome, email, telefone, CPF) e `Pedido` (número, cliente, produto, valor) — repare que o Pedido se relaciona com os objetos Cliente e Produto, não com textos soltos.

## Exercícios de compreensão (teóricos)

1. **Diferença entre Classe e Objeto?** A classe é o molde/planta que define atributos e métodos; o objeto é o item concreto criado a partir dela, com valores próprios. Planta da casa ≠ casa pronta.
2. **Por que a POO surgiu?** Porque sistemas grandes, com dados espalhados em variáveis e listas independentes, ficavam difíceis de manter, com duplicação e alto risco de erro. A POO organiza o conhecimento em objetos que representam o mundo real.
3. **O que são atributos?** As características/dados de um objeto (ex.: `nome`, `preco`, `estoque` de um produto).
4. **O que são métodos?** Os comportamentos/ações que o objeto executa (ex.: `vender()`, que diminui o estoque).
5. **O que é encapsulamento?** Proteger os dados do objeto (atributos `private`), permitindo o acesso apenas por métodos públicos (getters/setters).
6. **Quais benefícios ele oferece?** Protege as informações, evita alterações indevidas, aumenta a segurança e facilita a manutenção e a organização do código.
7. **O que é um construtor?** Um método especial, com o mesmo nome da classe, executado na criação do objeto para ele já nascer inicializado com os dados.
8. **Diferença entre atributo público e privado?** O público pode ser acessado/alterado de qualquer lugar do programa; o privado só pode ser acessado dentro da própria classe — de fora, só pelos getters/setters.

## Exercícios práticos (01 a 10)

- **Produto.java** — Exercício 01 (criar a classe `Produto`) e Exercício 02 (adicionar três atributos: `nome`, `preco`, `estoque`). **Arquivo em andamento**: ainda falta fechar a classe direito (tem uma chave `}` a mais) e, nos próximos passos, ele deve ganhar encapsulamento, construtor e getters/setters como o `Cliente`.
  - 💡 Como fazer: pense na classe como um molde — dentro dela você declara os atributos que todo produto tem, sem dar valor ainda: `String nome; double preco; int estoque;`. Os valores vêm depois, quando forem criados os objetos. Para deixar igual ao exemplo completo do material: atributos `private`, um construtor `Produto(String nome, double preco, int estoque)` com `this.` em cada um, e `get...`/`set...` para cada atributo.
- **Cliente.java** — Exercícios 04 a 08: criar a classe `Cliente` com quatro atributos (`nome`, `email`, `telefone`, `cpf`, conforme a modelagem da TechStore do material), construtor, getters e setters. Também é a Atividade Integradora 02 (Modelagem da Classe Cliente).
  - 💡 Como fazer: atributos `private` para encapsular; construtor com o mesmo nome da classe recebendo os quatro dados e usando `this.nome = nome;` etc.; um `get...` retornando cada atributo e um `set...` recebendo o novo valor. O método `exibirInformacoes()` mostra os dados do cliente.
- **Main.java** — Exercício 03 (criar dois objetos `Produto`), Exercício 09 (instanciar três clientes) e Exercício 10 (exibir as informações), além de testar getter/setter e montar os pedidos dos desafios.
  - 💡 Como fazer: objeto se cria com `new`: `Produto p = new Produto();` e depois `p.nome = "Mouse";` (o Produto ainda não tem construtor, então os atributos são preenchidos um a um). Já o cliente nasce pronto: `Cliente c = new Cliente("João", "joao@email.com", "51 99999-0001", "111.111.111-11");`. Para alterar/ler dado encapsulado, use `c.setTelefone(...)` e `c.getTelefone()`.

## Atividades integradoras

- **Atividade 01 — Modelagem da Classe Produto**: é o `Produto.java` (em andamento, ver acima).
  - 💡 Como fazer: molde com os atributos do produto; o passo seguinte é encapsular (`private`) e adicionar construtor + getters/setters, igual ao `Cliente`.
- **Atividade 02 — Modelagem da Classe Cliente**: é o `Cliente.java`.
  - 💡 Como fazer: quatro atributos privados, construtor, getters, setters e um método para exibir as informações.
- **Pedido.java** — Atividade 03, Modelagem da Classe Pedido: atributos `numero`, `cliente`, `produto` e `valor`, com construtor, getters, setters e `exibirResumo()`.
  - 💡 Como fazer: o segredo é o relacionamento — `cliente` e `produto` não são textos, são objetos (`private Cliente cliente; private Produto produto;`). O `valor` é calculado no construtor a partir do preço do produto. Como o `Produto` ainda não tem getters, o preço é lido direto (`produto.preco`); quando ele ganhar `getPreco()`, é só trocar.

## Desafios

- **Desafio Intermediário — Modelando a TechStore** (criar `Produto` e `Cliente` com construtores, getters e setters): o `Cliente.java` já está completo nesse padrão e o `Main.java` demonstra o uso; falta aplicar o mesmo padrão no `Produto.java`, que está em andamento.
  - 💡 Como fazer: copie a estrutura do `Cliente` para o `Produto` — atributos `private`, construtor com `this.`, getters e setters — e ajuste o `Main`/`Pedido` para criar produto com `new Produto("Mouse Gamer", 149.90, 20)` e ler com `getNome()`/`getPreco()`.
- **Desafio Avançado — Mini Domínio da TechStore** (criar `Produto`, `Cliente` e `Pedido`, modelar relacionamentos e documentar decisões): feito com `Cliente.java` + `Pedido.java` + `Main.java` (o `Produto.java` é a parte em andamento). As decisões de modelagem estão documentadas em comentário no topo do `Pedido.java`: o pedido guarda os objetos Cliente/Produto (não textos soltos), o valor vem do preço do produto e os atributos são encapsulados.
  - 💡 Como fazer: pense primeiro nas entidades do mundo real e em como elas se ligam ("um pedido tem um cliente e um produto"), depois escreva as classes. Documentar a decisão em comentário conta como evidência do desafio.

## Material de apoio: introdução à POO (slides)

Além do pacote da aula, há os slides **"Introdução à Programação Orientada a Objetos"** (material de apoio geral/conceitual, não é um exercício). Eles reforçam a mesma base da aula 15 por outro ângulo:

- **Abstração**: focar no que o objeto faz, ocultando os detalhes complexos de como ele faz — é o processo de reduzir a complexidade do projeto.
- **Objetos e classes no dia a dia**: a estante, o guarda-roupas e o armário são como as **classes** (as classificações), e os itens guardados neles são os **objetos**.
- **Classe como gabarito**: a classe define os atributos (propriedades) e métodos (operações/comportamentos) que os objetos terão; "a classe seria o gabarito, o objeto seria a peça".
- **Atributos = estado** do objeto (nome, cor, preço...); **métodos = comportamentos** que manipulam esse estado com integridade.
- **Fundamentos da POO**: **herança** (classes compartilham atributos e métodos), **encapsulamento** (modificadores de acesso) e **polimorfismo** (duas ou mais classes invocando métodos de mesma assinatura). Encapsulamento é o foco desta aula; herança e polimorfismo são o tema da próxima (aula 16) — os slides servem como uma prévia.

## Conceitos-chave
- Classe (molde) × objeto (instância concreta criada com `new`)
- Atributos (características) e métodos (comportamentos) juntos na classe
- Encapsulamento: `private` + getters/setters
- Construtor inicializando o objeto na criação, com `this.`
- Relacionamento entre classes: Pedido tem um Cliente e um Produto
