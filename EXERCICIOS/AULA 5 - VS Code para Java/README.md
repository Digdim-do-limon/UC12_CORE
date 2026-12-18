# Aula 5 — VS Code para Desenvolvimento Java

Nesta aula o Visual Studio Code foi configurado para desenvolvimento em Java: instalação do JDK, instalação do Extension Pack for Java (da Microsoft), uso do IntelliSense, criação do primeiro projeto Java e execução do primeiro programa, tanto pelo botão **Run** do VS Code quanto pelo terminal integrado (`javac` + `java`). A evidência oficial da aula é o "Ambiente Java funcional".

## O que foi estudado

- O ecossistema Java: **JDK** (kit de desenvolvimento, compila o código), **JRE** (ambiente de execução, com JVM + bibliotecas) e **JVM** (máquina virtual que executa o bytecode) — "Write Once, Run Anywhere" (escreva uma vez, execute em qualquer lugar).
- Verificação da instalação pelo terminal integrado (`` Ctrl + ` ``) com `java -version` e `javac -version`.
- Por que o VS Code precisa de extensões e o que o **Extension Pack for Java** instala (Language Support, Debugger, Test Runner, Maven e Project Manager).
- IntelliSense: o autocompletar do VS Code (ex.: ao digitar `System.` ele sugere os comandos).
- Criação do primeiro projeto (`Main.java`), execução pelo **Run**/**Debug** acima do método `main` e pelo terminal: `javac Main.java` gera o `Main.class` (bytecode) e `java Main` executa.
- Fluxo de compilação: `Main.java` → `javac` → `Main.class` → JVM → resultado.
- Organização profissional de projetos (pastas por aula dentro de `Exercicios`, projeto TechStore etc.), uso do terminal integrado e erros comuns (`java`/`javac` não reconhecidos e "Class not found" quando o nome do arquivo é diferente do nome da classe).

## Exercícios

- **Atividade Prática 01 — Validando o Ambiente** *(teórica/terminal, sem arquivo `.java`)*: executar `java -version` e `javac -version` no terminal integrado e registrar a versão do Java e a versão do compilador.
  - 💡 Como fazer: abra o terminal integrado com `` Ctrl + ` ``, digite os dois comandos um de cada vez e anote as versões que aparecerem. Se algum der "não é reconhecido", o JDK não está instalado ou as variáveis de ambiente precisam ser revisadas.
- **Atividade Prática 02 — Instalando Ferramentas** *(teórica/instalação, sem arquivo `.java`)*: instalar o **Extension Pack for Java** e verificar se o IntelliSense, o **Run** e o **Debug** estão funcionando.
  - 💡 Como fazer: abra as extensões com `Ctrl + Shift + X`, pesquise "Extension Pack for Java", instale a da Microsoft e aguarde a configuração automática. Depois abra um arquivo `.java` e confira se aparecem as sugestões ao digitar e os botões Run/Debug acima do `main`.
- **Aula5atividade3.java** — Atividade Prática 03, Primeiro Programa Java: exibe "Meu primeiro programa Java na UC12".
  - 💡 Como fazer: crie a classe pública com o mesmo nome do arquivo, dentro dela o `public static void main(String[] args)` e um `System.out.println("...")` com a mensagem entre aspas. Não esqueça o ponto e vírgula no fim da linha.
- **Aula5atividade4.java** — Atividade Prática 04, Personalizando Saídas: exibe nome, curso, turma e UC, um por linha.
  - 💡 Como fazer: use um `System.out.println()` para cada informação. Cada chamada pula uma linha automaticamente.
- **Aula5desafio.java** — Desafio da Aula: exibe um perfil profissional (nome, cidade e objetivo) com uma linha de asteriscos no final.
  - 💡 Como fazer: monte a "tela" linha por linha com vários `println`, na ordem em que quer que apareça. A linha de `*` é só um texto comum entre aspas.

## Conceitos-chave

- Diferença entre JDK, JRE e JVM
- Extension Pack for Java e IntelliSense no VS Code
- Estrutura de uma classe Java e método `main`
- `System.out.println()` para exibir texto
- Compilar com `javac` (gera o `.class`/bytecode) e executar com `java`
- Nome da classe pública igual ao nome do arquivo
