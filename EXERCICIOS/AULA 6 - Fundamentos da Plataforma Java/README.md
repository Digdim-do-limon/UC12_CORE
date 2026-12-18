# Aula 6 — Fundamentos da Plataforma Java e Estrutura dos Programas

Nesta aula começou oficialmente o estudo da linguagem Java: como a plataforma funciona por dentro (JDK, JRE, JVM e bytecode), como um programa é compilado e executado e qual é a estrutura básica de um programa Java (classe, método `main` e `System.out.println()`).

## O que foi estudado

- O que é Java: linguagem criada para rodar em qualquer sistema operacional (Windows, Linux, macOS) — "Write Once, Run Anywhere" (escreva uma vez, execute em qualquer lugar).
- A arquitetura da plataforma: o **JDK** (kit de desenvolvimento, com o compilador `javac`) contém o **JRE** (ambiente de execução, com JVM + bibliotecas), que contém a **JVM** (máquina virtual que executa os programas).
- Como um programa Java funciona: código-fonte (`Main.java`) → compilação com `javac` → bytecode (`Main.class`) → execução pela JVM → resultado na tela. Se houver erro, a compilação é interrompida.
- Diferença entre arquivo-fonte (`.java`, editável, escrito pelo programador) e arquivo compilado (`.class`, gerado automaticamente, com o bytecode que a JVM executa).
- Estrutura de um programa Java: a **classe** (`public class Main`, com nome igual ao do arquivo), o **método `main`** (`public static void main(String[] args)`, ponto inicial que a JVM procura) e o **`System.out.println()`** (exibe mensagens na tela).
- Execução pelo VS Code (botão **Run**) e pelo terminal (`javac Main.java` e depois `java Main`).
- Erros comuns: `';' expected` (faltou o ponto e vírgula), "Class not found" (nome da classe diferente do nome do arquivo) e "Main method not found" (método `main` ausente ou escrito errado).
- Boas práticas: salvar com frequência, usar nomes adequados, corrigir erros assim que aparecerem, testar trechos pequenos e observar as mensagens do compilador.

## Exercícios

- **Atividade Prática 01 — Arquitetura Java** *(teórica, sem arquivo `.java`)*: responder qual componente da plataforma executa programas, qual fornece o ambiente de execução e qual fornece as ferramentas de desenvolvimento. Respostas: **1. JVM** (executa os programas), **2. JRE** (ambiente de execução) e **3. JDK** (ferramentas de desenvolvimento).
  - 💡 Como fazer: lembre da "boneca russa" da plataforma — o JDK contém o JRE, que contém a JVM. Quem programa usa o JDK; quem só executa precisa do JRE; e quem roda o bytecode é a JVM.
- **Aula6atividade2.java** — Atividade Prática 02, Primeiro Programa: cria e executa uma aplicação Java que exibe "Olá UC12" pelo VS Code.
  - 💡 Como fazer: crie a classe pública com o mesmo nome do arquivo, o método `main` dentro dela e um `System.out.println("Olá UC12");`. Salve e clique em **Run** acima do `main`.
- **Atividade Prática 03 — Compilação Manual** *(terminal, sem arquivo `.java` novo — usa o programa da atividade 02)*: compilar com `javac`, verificar a criação do arquivo `.class`, executar com `java` e registrar os resultados.
  - 💡 Como fazer: no terminal integrado, dentro da pasta do arquivo, rode `javac Aula6atividade2.java` (isso gera o `Aula6atividade2.class`, o bytecode) e depois `java Aula6atividade2` (sem a extensão `.class`) para a JVM executar e mostrar "Olá UC12".
- **Aula6atividade4.java** — Atividade Prática 04, Estrutura do Programa: localiza e marca no código, com comentários, a classe, o método `main` e o `System.out.println()`.
  - 💡 Como fazer: pegue o programa da atividade 02 e comente cada parte: a linha do `public class ...` é a classe, a do `public static void main(...)` é o método `main` e a do `System.out.println(...)` é o comando que exibe na tela.
- **Aula6atividade5.java** — Atividade Prática 05, Personalizando a Saída: exibe nome, cidade, curso e turma, um por linha.
  - 💡 Como fazer: use um `System.out.println()` para cada informação, com o rótulo na frente do dado (ex.: `System.out.println("Nome: João Silva");`). Cada `println` pula uma linha automaticamente.
- **Aula6desafio.java** — Desafio da Aula, Perfil do Desenvolvedor: apresenta título, nome, cidade, curso e objetivo profissional, fechando com uma linha de asteriscos, usando múltiplos `System.out.println()`.
  - 💡 Como fazer: monte a saída linha por linha na ordem pedida — título primeiro, informações depois e a linha de `*` por último. Confira se executa sem erros pelo **Run**.

## Conceitos-chave

- JDK (desenvolver), JRE (executar) e JVM (rodar o bytecode)
- Compilação: `.java` → `javac` → `.class` (bytecode) → JVM
- Estrutura do programa: classe, método `main` e `System.out.println()`
- Nome da classe pública igual ao nome do arquivo
- Executar pelo VS Code (**Run**) e pelo terminal (`javac` + `java`)
