# Aula 16 — Herança e polimorfismo em Java

Nesta aula a TechStore aprendeu a representar entidades diferentes que compartilham características sem copiar as mesmas regras em todas as classes: um produto físico e um serviço de instalação são itens do catálogo (descrição e preço), mas cada um se apresenta do seu jeito. A **herança** (`extends`) cria a especialização e o **polimorfismo** permite tratar todos os itens por uma referência comum, sem testar o tipo de cada um.

## O que foi estudado

- Herança como relação **"é um tipo de"** (ProdutoFisico é um ItemCatalogo), diferente de composição (**"tem um"**: Pedido tem itens) e associação (Cliente realiza pedido)
- `extends`, chamada `super(...)` no construtor e `super.metodo()` para reaproveitar a implementação da superclasse
- **Sobrescrita** com `@Override` (redefinir método herdado, mesma assinatura) x **sobrecarga** (mesmo nome, parâmetros diferentes)
- Polimorfismo: referência do tipo-base apontando para objeto de subclasse executa o método do tipo real do objeto
- Limites da herança: uma única superclasse direta, construtores não são herdados, atributos `private` da base não são acessados diretamente
- Classes abstratas e interfaces foram só antecipadas no conceito (aprofundadas na Aula 17) — não foram usadas aqui

## Exercícios de compreensão (teóricos)

1. **Por que herança não deve ser usada só para evitar cópia de código?** Porque herança cria um compromisso permanente entre as classes: mudar a classe-base afeta todas as subclasses. Se a relação não for de especialização de verdade, o sistema fica rígido e difícil de manter. Reaproveitar linhas sem sentido no domínio sai mais caro depois.
2. **"É um tipo de" x "tem um" na TechStore:** ProdutoFisico **é um** ItemCatalogo (herança). Pedido **tem** itens do catálogo (composição — o pedido guarda uma lista de itens, ele não é um item).
3. **Por que o construtor da superclasse não é herdado?** Porque construtor serve para inicializar a própria classe e tem o nome dela. A subclasse cria o seu construtor e chama o da base com `super(...)` para inicializar a parte herdada.
4. **Papel do `@Override`:** pedir ao compilador que confira se o método realmente sobrescreve um método da superclasse. Se a assinatura estiver errada, ele avisa na hora, em vez de criar um método novo silenciosamente.
5. **Referência da superclasse apontando para objeto de subclasse:** a variável enxerga só os métodos do tipo-base, mas, ao chamar um método sobrescrito, quem executa é a implementação do objeto real (a subclasse). É o polimorfismo.
6. **Sobrescrita x sobrecarga:** na sobrescrita, a subclasse redefine um método herdado com a mesma assinatura; na sobrecarga, são métodos com o mesmo nome e parâmetros diferentes, podendo estar na mesma classe.
7. **Risco de hierarquia mal planejada:** uma mudança na classe-base quebra várias subclasses de uma vez, ou uma subclasse passa a violar as regras prometidas pela base e surpreende o resto do sistema.
8. **Quando preferir composição:** quando a relação é "tem um" ou quando a combinação muda com o tempo. Ex.: Pedido tem itens e tem um cliente — compor com listas e referências é mais flexível do que herdar de Produto.

## Exercícios práticos (9 a 23) e atividades integradoras

- **ItemCatalogo.java** — Exercícios 9 a 12: superclasse com `descricao` e `preco` privados, construtor que inicializa os dois, getters e o método `apresentar()`. Também valida descrição vazia e preço negativo.
  - 💡 Como fazer: o que é comum a todos os itens fica na classe-base. Atributos `private` + getters mantêm o encapsulamento da Aula 15; o construtor recebe os valores e usa `this.descricao = descricao` para diferenciar atributo de parâmetro.
- **ProdutoFisico.java** — Exercícios 13 a 16: subclasse com `extends ItemCatalogo`, atributo próprio `estoque`, `super(descricao, preco)` no construtor e `apresentar()` sobrescrito com `@Override`.
  - 💡 Como fazer: `super(...)` precisa ser a **primeira** instrução do construtor. Na sobrescrita, reaproveite a parte comum com `super.apresentar()` e só acrescente o detalhe (`| estoque: ...`) — assim a formatação de descrição/preço existe num lugar só.
- **Servico.java** — Exercícios 20 e 21: segunda subclasse, para serviço (sem estoque, com `duracaoHoras`), também sobrescrevendo `apresentar()`.
  - 💡 Como fazer: siga o mesmo padrão do ProdutoFisico, trocando o atributo específico. Se você precisou copiar descrição/preço de novo, a modelagem está errada: isso já vem da superclasse.
- **Main.java** — Exercícios 17 a 19 e 22 e 23 + integradoras 13.1 (catálogo especializado) e 13.2 (relatório sem condicionais por tipo): dois produtos físicos, referência `ItemCatalogo` para objeto `ProdutoFisico` e `ArrayList<ItemCatalogo>` misto percorrido sem testar tipos.
  - 💡 Como fazer: declare a lista como `ArrayList<ItemCatalogo>`; ela aceita qualquer subclasse. No laço, chame `item.apresentar()` para todos — cada objeto responde com sua sobrescrita. Nada de `instanceof` nem cadeia de `if`s por tipo: é isso que torna o relatório extensível.
- **Atividade integradora 13.3 (teórica) — Revisão de modelagem:** um colega propôs `Pedido extends Produto`. **Proposta rejeitada:** pedido não é um tipo de produto; ele **tem** produtos (composição) e se relaciona com um cliente (associação). Se Pedido herdasse de Produto, herdaria preço e estoque sem sentido e só poderia representar um produto por vez. Relação adequada: `Pedido` guarda uma lista de itens (ex.: `ArrayList<ItemCatalogo>`) e uma referência ao cliente; Produto/ItemCatalogo cuida de descrição, preço e apresentação; Pedido cuida de reunir itens, calcular o total e registrar a compra.

## Desafios

- **Aula16desafiointermediario.java** — Desafio intermediário (obrigatório): catálogo polimórfico TechStore com 5 itens (produtos físicos e serviços) em uma única coleção, relatório sem condicionais por tipo e soma dos preços usando o getter herdado.
  - 💡 Como fazer: monte a `ArrayList<ItemCatalogo>`, adicione objetos das duas subclasses e percorra chamando `apresentar()` e `getPreco()`. Justifique a herança pelo "é um tipo de" e mantenha tudo encapsulado.
- **ProdutoDigital.java + Aula16desafioavancado.java** — Desafio avançado (opcional): terceira especialização (produto digital, ex.: licença de software) acrescentada **sem alterar o laço** que apresenta os itens, validações de entrada e relatório com 6 itens, incluindo teste com dados inválidos.
  - 💡 Como fazer: crie a nova subclasse respeitando o mesmo contrato (`apresentar()`) e adicione os objetos na mesma lista — o relatório não muda. Valide nos construtores com `if` (preço/estoque/duração/tamanho negativos são corrigidos com aviso). Sem interfaces: isso é a Aula 17.

## Como compilar e executar

Na pasta da aula, sem `package`:

```bash
javac ItemCatalogo.java ProdutoFisico.java Servico.java ProdutoDigital.java Main.java Aula16desafiointermediario.java Aula16desafioavancado.java
java Main
java Aula16desafiointermediario
java Aula16desafioavancado
```

## Testes realizados

- `Main`: dois produtos físicos, referência do tipo-base e catálogo misto de 5 itens apresentados sem teste de tipo.
- Desafio intermediário: 5 itens de dois tipos, relatório único e soma dos preços.
- Desafio avançado: 6 itens de três tipos no mesmo laço; entradas inválidas (preço e estoque negativos, duração zero, descrição vazia e tamanho negativo) geram aviso e são corrigidas, sem quebrar o programa.

## Conceitos-chave

- `extends`, `super(...)`, `super.metodo()` e `@Override`
- Sobrescrita x sobrecarga
- Polimorfismo por referência da superclasse e `ArrayList` do tipo-base
- Herança ("é um tipo de") x composição ("tem um")
