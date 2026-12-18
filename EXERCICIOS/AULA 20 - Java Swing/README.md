# Aula 20 — Java Swing: primeira interface gráfica desktop

Nesta aula a TechStore trocou a View textual do terminal por uma **janela desktop** com Java Swing: `JFrame` (a janela), `JPanel` (painéis que agrupam componentes), `JLabel` (rótulos de apresentação) e **Layout Managers** que organizam os componentes sem coordenadas fixas. Como a arquitetura MVC foi montada na Aula 19, o Model e as regras de estoque não mudaram — mudou só a forma de interação. É a aula que encerra a Fase I da UC12.

## O que foi estudado

- Swing (`javax.swing`): contêineres, componentes e gerenciadores de layout
- `JFrame` e seu ciclo de vida: título, operação de fechamento, `pack()`, centralizar e só então `setVisible(true)`
- `JPanel` para dividir a tela em regiões (cabeçalho, formulário, resultado)
- `JLabel` para identificar campos e mostrar resultados (não guarda regra de negócio)
- Layout Managers: `FlowLayout` (sequência), `BorderLayout` (regiões), `GridLayout` (grade uniforme) e `GridBagLayout` (formulários flexíveis, citado no PDF)
- `JTextField` (`getText()` devolve `String`) e `JButton` com `ActionListener` como apoio à interação
- Event Dispatch Thread (EDT): criar/atualizar componentes com `SwingUtilities.invokeLater`
- Swing dentro do MVC: a janela é a View; Controller coordena o clique; Model preserva as regras

## Como está organizado

Cada janela compilável fica em sua própria subpasta, porque várias partes têm classes com o mesmo nome (`Produto`, `Main`):

- `01-exemplo-primeira-janela/` — exemplo executável do PDF (`PrimeiraJanela.java`)
- `02-exercicios-praticos/` — exercícios práticos 9 a 23 em uma janela só (`Aula20atividade1.java`)
- `03-integradora-primeira-tela/` — atividade integradora 16.1
- `04-integradora-consulta-produto/` — atividade integradora 16.2 (MVC com Swing)
- `05-desafio-intermediario/` — desafio intermediário (obrigatório)
- `06-desafio-avancado/` — desafio avançado (opcional): consulta + venda

## Exercícios de compreensão (1 a 8) — respostas

1. **View textual x View Swing:** a textual apresenta com `System.out` e pode receber dados por `Scanner`, em sequência de comandos; a Swing oferece janela com áreas de apresentação e controles visuais (campo, botão, rótulos), reagindo a eventos. O Model e as regras são os mesmos nos dois casos.
2. **JFrame x JPanel:** o `JFrame` é a janela de nível superior (título, fechamento, visibilidade); o `JPanel` é um contêiner leve para agrupar componentes dentro da janela, dividindo a tela em regiões de formulário, ações e resultados.
3. **Função do JLabel:** apresentar texto não editável — identificar um campo, dar instruções ou mostrar resultado. Não substitui campo de entrada nem deve guardar regras do domínio.
4. **Layout Managers x coordenadas fixas:** layouts calculam posição e tamanho conforme o espaço disponível, então a interface se adapta a redimensionamento, fontes e sistemas diferentes. Coordenadas absolutas cortam ou desalinham componentes quando a janela muda de tamanho.
5. **Operação demorada bloqueando a EDT:** a interface congela — não redesenha, não responde a cliques — até a operação terminar, porque a mesma thread cuida dos eventos e do desenho.
6. **Por que `getText()` exige conversão:** ele sempre retorna `String`, mesmo que a pessoa digite números. Para usar como quantidade/preço é preciso converter (ex.: `Integer.parseInt`) e tratar o erro se o texto não for número válido (`NumberFormatException`).
7. **Controller no clique do botão:** coordenar a operação — ler os campos da View, validar a entrada, chamar o Model e mandar a View mostrar o resultado. O código do evento deve ser pequeno e delegar, sem regra de estoque dentro do `ActionListener`.
8. **Como a Aula 19 facilita trocar a View:** as regras ficaram no Model e a coordenação no Controller, então substituir a View textual pela janela Swing não exige reescrever o domínio — só muda a camada de apresentação.

## Exercícios práticos (9 a 23)

Os exercícios 9 a 23 são passos de construção de uma mesma janela, reunidos em `02-exercicios-praticos/Aula20atividade1.java`, com o número de cada passo nos comentários do código: JFrame "TechStore" (9), operação de fechamento (10), JPanel no JFrame (11), JLabel de título (12), FlowLayout (13), BorderLayout (14), cabeçalho e painel central (15), rótulos de produto e estoque (16), campo de texto (17), botão de consulta (18), atualizar JLabel no clique (19), tratar entrada vazia (20), redimensionar e observar o layout (21, manual ao executar), sem coordenadas absolutas (22) e documentar/publicar evidências (23, este README).

- 💡 Como fazer: monte a janela dentro de `SwingUtilities.invokeLater`, adicione os componentes aos painéis **antes** de `pack()`/`setVisible(true)` e deixe o `ActionListener` pequeno — ler o campo, tratar vazio e atualizar o rótulo. Compile com `javac Aula20atividade1.java` e rode `java Aula20atividade1`.

## Atividades integradoras

- **16.1 — Primeira tela TechStore** — `03-integradora-primeira-tela/Aula20integradora1.java`: janela de apresentação com título, área central e mensagem de orientação, painéis em `BorderLayout`/`FlowLayout` e `JLabel` identificando as regiões. Validar abertura, fechamento e redimensionamento ao executar.
  - 💡 Como fazer: um painel por região (`NORTH`, `CENTER`, `SOUTH`), cada um com seu próprio layout interno; nada de posição absoluta.
- **16.2 — Consulta visual de produto** — `04-integradora-consulta-produto/` (`Produto.java`, `ProdutoViewSwing.java`, `ProdutoController.java`, `Main.java`): campo de entrada, botão e área de resultado; o Model fornece os dados e a View só apresenta. Responsabilidades registradas nos comentários de cada classe.
  - 💡 Como fazer: a View expõe métodos para ler o campo e atualizar o rótulo; quem busca no catálogo e decide a mensagem é o Controller.
- **16.3 — Revisão de usabilidade (teórica):** rótulos pouco claros devem ser reescritos com o nome completo da informação (ex.: "Quantidade da venda:" em vez de "Qtd:"); campos desalinhados se resolvem agrupando rótulo+campo em painéis com `FlowLayout`/`GridLayout`; componentes cortados ao redimensionar indicam coordenadas fixas ou tamanho travado — trocar por Layout Managers e `pack()` deixa a janela se ajustar. Justificativa: legibilidade (rótulos claros e consistentes), consistência (mesmo padrão visual nas telas) e manutenção (mudar um painel não reconstrói a janela toda).
  - 💡 Como fazer: primeiro corrija o layout (estrutura), depois os textos dos rótulos; teste redimensionando a janela nos dois sentidos.

## Desafios

- **Desafio intermediário — Primeira interface TechStore (obrigatório)** — `05-desafio-intermediario/` (`Produto.java`, `ConsultaProdutoView.java`, `ConsultaProdutoController.java`, `Main.java`): Swing com `JFrame`, `JPanel`, `JLabel` e Layout Managers (`BorderLayout`, `FlowLayout`, `GridLayout`), campo e botão de consulta usando o Model da Aula 19, exibindo nome e estoque, tratando entrada vazia, permitindo redimensionamento e mantendo as regras fora da View. **Falta a captura de tela da aplicação em funcionamento**: executar a janela, consultar um produto (ex.: Mouse) e salvar o print junto ao código no repositório.
  - 💡 Como fazer: nome e estoque em `JLabel`s próprios dentro de um painel de resultado; entrada vazia ou produto inexistente só trocam a mensagem, sem fechar a janela.
- **Desafio avançado — Painel desktop TechStore (opcional)** — `06-desafio-avancado/` (`Produto.java`, `PainelTechStoreView.java`, `VendaController.java`, `Main.java`): consulta e solicitação de venda; a View coleta nome e quantidade, o Controller coordena (inclusive converter a quantidade e tratar `NumberFormatException`) e o Model valida o estoque, com mensagens de sucesso ou recusa sem fechar a janela. Sem JDBC/banco de dados, que é a Aula 21.
  - 💡 Como fazer: `getText()` devolve `String` — converta com `Integer.parseInt` dentro de `try/catch` e só então chame `produto.vender(quantidade)`.

## Conceitos-chave

- Criar e atualizar componentes na EDT (`SwingUtilities.invokeLater`)
- Layout Managers em vez de posições absolutas
- View apresenta, Controller coordena o evento, Model guarda a regra
- Entrada inválida mostra mensagem e a janela continua aberta
