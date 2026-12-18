# Aula 17 — Interfaces e classes abstratas em Java

Nesta aula a TechStore precisou padronizar comportamentos sem forçar herança artificial: venda e serviço são processos diferentes, mas os dois precisam gerar a descrição de um comprovante. A **interface** define esse contrato de capacidade (`implements`), enquanto a **classe abstrata** reúne estado e regras de uma família de verdade (registros com código e validação), exigindo que cada subclasse implemente o que é específico dela.

## O que foi estudado

- Abstração e contratos: o contrato diz **o que** pode ser solicitado; a implementação decide **como**
- Interface: `implements`, métodos abstratos por padrão, sem construtor nem atributos de instância; uma classe pode implementar várias interfaces
- Classe abstrata: `abstract`, pode ter estado, construtor, métodos concretos e métodos abstratos; não pode ser instanciada com `new`
- Critérios de escolha: família com estado/regras compartilhados → classe abstrata; capacidade comum entre classes diferentes → interface
- Polimorfismo por abstrações: lista da interface ou da classe abstrata, mesmo método chamado em todos, sem `if` por tipo

## Exercícios de compreensão (teóricos)

1. **Contrato sem superclasse comum:** porque o compromisso é sobre uma capacidade ("saber se identificar", "gerar descrição"), não sobre uma origem. Produto e Cliente não são da mesma família, mas os dois podem assumir o mesmo compromisso.
2. **Classe concreta x abstrata x interface:** a concreta pode ser instanciada e tem tudo implementado; a abstrata representa um conceito geral, pode guardar estado e métodos prontos, mas não é instanciada e pode exigir métodos das subclasses; a interface só define o contrato de métodos, sem estado de instância nem construtor.
3. **Por que não instanciar classe abstrata:** porque ela está incompleta de propósito — falta a parte específica (ex.: como resumir). Só existem objetos das subclasses concretas, que completam o comportamento.
4. **Papel de `implements` e `@Override`:** `implements` declara que a classe assume o contrato e se obriga a fornecer os métodos; `@Override` faz o compilador conferir se a implementação está com a assinatura certa.
5. **Vantagem da lista de referências de interface:** reunir objetos de classes diferentes e tratar todos pelo contrato. Adicionar um tipo novo não exige reescrever o laço de exibição.
6. **Quando a classe abstrata é mais apropriada:** quando há uma família legítima com estado e implementação compartilhados — ex.: registros que têm código e a mesma validação de código positivo.
7. **Contratos muito amplos prejudicam:** obrigam classes a prometer operações que não conseguem cumprir direito, acoplam tudo e qualquer mudança no contrato quebra muitas classes de uma vez. Contrato bom é pequeno e com responsabilidade clara.
8. **Cenário TechStore de capacidade compartilhada:** venda de equipamento e serviço de instalação gerando comprovante — dados e fluxos distintos, mesma capacidade de gerar descrição. (Produto e Cliente se identificando é outro exemplo, usado nos exercícios práticos.)

## Exercícios práticos (9 a 23) e atividades integradoras

- **Identificavel.java** — Exercício 9: interface com o método `identificar()`.
  - 💡 Como fazer: na interface, declare só a assinatura `String identificar();`, sem corpo. Métodos de interface já são públicos e abstratos por padrão.
- **Produto.java** — Exercício 10: classe que implementa `Identificavel`, com dados encapsulados e validação de código/preço.
  - 💡 Como fazer: escreva `public class Produto implements Identificavel` e implemente `identificar()` como `public`, com `@Override`. Se esquecer o método, o código não compila — é o contrato cobrando.
- **Cliente.java** — Exercício 11: outra classe, sem relação com Produto, assumindo o mesmo contrato.
  - 💡 Como fazer: mesmo padrão do Produto; repare que cada um monta sua identificação do seu jeito.
- **Registro.java** — Exercícios 14, 15, 16 e 22: classe abstrata com `codigo` privado, construtor com validação de código positivo, getter, método concreto `cabecalho()` e método abstrato `resumir()`.
  - 💡 Como fazer: marque a classe e o método incompleto com `abstract`. A validação fica no construtor da base para todas as subclasses herdarem a regra sem repetir o `if`.
- **RegistroVenda.java** — Exercícios 17 e 18: subclasse que herda código/validação e implementa `resumir()` com `@Override` (também implementa `Comprovante`, usado no desafio avançado).
  - 💡 Como fazer: `extends Registro`, chame `super(codigo)` na primeira linha do construtor e implemente o método abstrato. Uma classe estende uma só classe, mas pode implementar interfaces ao mesmo tempo.
- **RegistroServico.java** — Exercício 19: segunda subclasse, mesmo padrão com dados de serviço.
  - 💡 Como fazer: copie o padrão, não o código da regra — código e validação já vêm da classe abstrata.
- **Main.java** — Exercícios 12, 13, 20 e 23 + integradora 14.2 (registros especializados): instancia Produto/Cliente, lista de `Identificavel`, polimorfismo com referências `Registro` e testes válidos/inválidos.
  - 💡 Como fazer: declare as listas pelo tipo abstrato (`ArrayList<Identificavel>`, `ArrayList<Registro>`). Para validar a impossibilidade de instanciar a abstrata, tente `new Registro(999)` e veja o erro de compilação — no código entregue, essa linha ficou comentada.
- **Comprovante.java, Venda.java e Servico.java** — Atividade integradora 14.1 (padronização de comprovantes): contrato `gerarDescricao()` e duas implementações encapsuladas.
  - 💡 Como fazer: antes do código, separe as responsabilidades — o contrato garante que existe uma descrição; cada classe guarda seus dados e monta a sua. Quem imprime depende só da interface.
- **Exercício 21 (teórico) — Comparação dos dois modelos:** no modelo de **interface** (Identificavel/Comprovante), classes sem parentesco compartilham só uma capacidade; nada de estado é compartilhado, e cada classe se vira com seus dados. No modelo de **classe abstrata** (Registro), há uma família com estado e regra comuns (código + validação), e a base já entrega parte pronta, exigindo só o resumo específico. Resumo: capacidade comum → interface; família com base compartilhada → classe abstrata. Usar os dois juntos também é válido, como nos registros do desafio avançado.
- **Atividade integradora 14.3 (teórica) — Análise de arquitetura:** a proposta de uma classe gigante de comprovantes com vários `if`s por tipo funciona no começo, mas concentra todas as regras num lugar só: cada modalidade nova exige abrir a classe, adicionar mais um `if` e correr o risco de quebrar as modalidades antigas; os dados de todos os tipos ficam misturados e os testes ficam mais difíceis. Com a interface, cada modalidade é uma classe pequena e coesa, o relatório depende só do contrato e incluir um tipo novo não toca no código existente. **Recomendação:** adotar a interface `Comprovante`, mantendo contratos pequenos e uma classe por modalidade.

## Desafios

- **Aula17desafiointermediario.java** — Desafio intermediário (obrigatório): central de comprovantes com 4 operações (vendas e serviços) em `ArrayList<Comprovante>` e relatório único pelo contrato.
  - 💡 Como fazer: a rotina de relatório chama `gerarDescricao()` sem conhecer `Venda` nem `Servico`. Documente por que interface (e não classe-base) foi a escolha: não há estado comum, só capacidade comum.
- **RegistroDevolucao.java + Aula17desafioavancado.java** — Desafio avançado (opcional): terceira modalidade (devolução) na família `Registro` e no contrato `Comprovante`, relatório polimórfico e testes de entradas inválidas. Sem MVC/Swing.
  - 💡 Como fazer: a classe abstrata só entrou porque há justificativa real (código + validação compartilhados). Para um quarto tipo, crie a nova classe implementando o contrato e adicione na lista — o laço principal não muda.

## Como compilar e executar

Na pasta da aula, sem `package`:

```bash
javac Identificavel.java Produto.java Cliente.java Registro.java RegistroVenda.java RegistroServico.java RegistroDevolucao.java Comprovante.java Venda.java Servico.java Main.java Aula17desafiointermediario.java Aula17desafioavancado.java
java Main
java Aula17desafiointermediario
java Aula17desafioavancado
```

## Testes realizados (exercício 23)

- **Válidos:** Produto/Cliente se identificando, lista de `Identificavel` com 4 objetos, registros de venda/serviço resumidos por referências `Registro`, 4 comprovantes no desafio intermediário e 4 registros de 3 modalidades no avançado.
- **Inválidos:** código de registro negativo e zero geram aviso e são corrigidos para 0; valor negativo de venda/serviço é corrigido para R$ 0,00. O programa não quebra e o relatório continua.
- **Classe abstrata:** `new Registro(...)` não compila (linha comentada no `Main.java` como evidência da integradora 14.2).

## Conceitos-chave

- `interface`, `implements` e contrato de comportamento
- `abstract`: classe abstrata, método abstrato e método concreto
- `extends` (uma classe) x `implements` (várias interfaces)
- Polimorfismo por interface e por classe abstrata
