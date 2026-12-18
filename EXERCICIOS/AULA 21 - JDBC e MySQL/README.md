# Aula 21 — Java JDBC: primeira conexão com MySQL

Nesta aula a TechStore ganhou **persistência**: os produtos deixaram de viver só em `ArrayList` (que some quando o programa fecha) e passaram a ser consultados em um banco **MySQL** usando **JDBC**, com o driver **MySQL Connector/J** baixado pelo Maven. O raciocínio de POO, MVC e DAO das aulas anteriores continua valendo — agora o DAO acessa o banco de verdade, com `PreparedStatement`, `ResultSet`, `try-with-resources` e credenciais fora do código.

> ⚠️ **Segurança:** usuário e senha vêm das variáveis de ambiente `DB_USER` e `DB_PASSWORD`. Nunca grave senha no código, neste README ou no GitHub, e evite usar a conta `root` na aplicação — prefira um usuário com privilégios restritos ao banco didático.

## O que foi estudado

- Memória temporária (`ArrayList`) x persistência em banco relacional
- MySQL: tabelas, colunas, linhas, chave primária e SQL (`CREATE TABLE`, `INSERT`, `SELECT`)
- JDBC (API do Java) x Connector/J (driver específico do MySQL) x MySQL Server (o banco)
- Arquitetura: View apresenta, Controller coordena, Model valida, DAO concentra o acesso aos dados
- Maven e a dependência `com.mysql:mysql-connector-j` no `pom.xml`
- `DriverManager.getConnection` e a URL `jdbc:mysql://localhost:3306/techstore_aula21`
- `PreparedStatement` com parâmetros `?` (proteção contra injeção de SQL), `ResultSet` com `next()`, `executeQuery` x `executeUpdate`
- `try-with-resources` fechando conexão/consulta e tratamento de `SQLException`
- Diagnóstico de erros frequentes (driver ausente, servidor/porta, acesso negado, banco/tabela inexistentes)

## Como está organizado

- `banco/techstore_aula21.sql` — script de criação do banco, da tabela e dos registros (exercícios 11 a 14)
- `desafio-intermediario/` — projeto Maven com `PrimeiraConexao.java` (exercícios 15 a 21, integradoras 18.1/18.2 e desafio intermediário)
- `desafio-avancado/` — projeto Maven com MVC + `ProdutoDao` (desafio avançado)

## Pré-requisitos e preparação do ambiente

- JDK 17 ou superior (`java -version`), Maven (`mvn -version`), MySQL Server 8.0 ou superior iniciado e MySQL Workbench (ou cliente SQL equivalente)
- Host, porta (padrão local: 3306), nome do banco e usuário autorizado conferidos
- Variáveis de ambiente `DB_USER` e `DB_PASSWORD` configuradas na sessão do terminal ou no ambiente de execução do VS Code

## Exercícios de compreensão (1 a 8) — respostas

1. **Por que ArrayList não substitui o banco?** Porque a lista guarda objetos só enquanto o processo está em execução; ao fechar o programa, os registros somem. O banco relacional conserva os dados entre execuções, permite consultas estruturadas e impõe regras como chave primária.
2. **JDBC x MySQL Server x Connector/J:** JDBC é a API do Java para falar com fontes de dados (`Connection`, `PreparedStatement`, `ResultSet`); o MySQL Server é o banco que guarda as tabelas; o Connector/J é o driver que implementa a comunicação entre os dois. O driver não substitui o servidor nem cria o banco sozinho.
3. **Responsabilidade da Connection:** representar uma sessão de comunicação aberta com o banco, pela qual os comandos SQL são enviados. Não é uma tabela nem uma lista de resultados, e deve ser encerrada ao terminar a operação.
4. **PreparedStatement x concatenação de SQL:** com parâmetros `?`, os valores são enviados separadamente do comando, o que reduz o risco de injeção de SQL e deixa o código mais claro. Concatenar texto digitado pelo usuário direto no SQL é inseguro e proibido nesta aula.
5. **Como o ResultSet percorre as linhas:** ele representa as linhas devolvidas pelo `SELECT`; o cursor começa antes da primeira linha e avança com `next()`, que retorna `false` quando acabam os registros. Dentro do laço, `getInt("id")`, `getString("nome")` etc. leem as colunas da linha atual.
6. **executeQuery x executeUpdate:** `executeQuery` é para consultas que retornam `ResultSet` (`SELECT`); `executeUpdate` é para comandos que alteram dados (`INSERT`, `UPDATE`, `DELETE`) e retorna a quantidade de linhas afetadas.
7. **Importância do try-with-resources:** fecha `Connection`, `PreparedStatement` e `ResultSet` automaticamente ao sair do bloco, inclusive quando acontece um erro — sem vazar conexões abertas no servidor.
8. **Por que a View Swing não abre conexões:** porque apresentação e acesso a dados são responsabilidades diferentes. Se o botão abrisse a conexão, qualquer falha de banco ficaria misturada com a tela e seria difícil diagnosticar, testar e trocar o armazenamento. Quem acessa o banco é o DAO, coordenado pelo Controller.

## Exercícios práticos (9 a 23)

- **9 e 10 — Verificar JDK/Maven e iniciar o MySQL:** conferir `java -version` e `mvn -version`, iniciar o serviço MySQL e validar o acesso pelo Workbench.
  - 💡 Como fazer: teste uma coisa de cada vez — primeiro o Java/Maven, depois o servidor, depois as credenciais.
- **11 a 14 — Banco, tabela, registros e SELECT:** script em `banco/techstore_aula21.sql` (banco `techstore_aula21`, tabela `produtos` com chave primária e `CHECK (estoque >= 0)`, três produtos inseridos e `SELECT` de conferência).
  - 💡 Como fazer: execute o script no Workbench em ambiente de laboratório. Rodar de novo acrescenta linhas pelos `INSERT`s; não execute `DROP DATABASE` sem autorização.
- **15 e 16 — Projeto Maven + Connector/J:** `desafio-intermediario/pom.xml` com a dependência `com.mysql:mysql-connector-j` (versão do exemplo do PDF; ajuste se o laboratório usar outra compatível).
  - 💡 Como fazer: sem o driver no classpath, o erro é "No suitable driver" — confira o `pom.xml` antes de mexer no código.
- **17 — Credenciais no ambiente:** configurar `DB_USER` e `DB_PASSWORD` fora do código.
  - 💡 Como fazer: no terminal da sessão ou nas configurações de execução do VS Code; nunca commitar a senha.
- **18 a 21 — PrimeiraConexao:** `desafio-intermediario/src/main/java/techstore/PrimeiraConexao.java` estabelece a conexão com `DriverManager` (19), executa `SELECT` com `PreparedStatement` (20) e percorre o `ResultSet` exibindo os produtos (21).
  - 💡 Como fazer: URL `jdbc:mysql://localhost:3306/techstore_aula21`, parâmetro com `setInt(1, 0)` e tudo dentro de `try-with-resources`. Execute pela opção Run do VS Code com suporte a Maven e Java.
- **22 — Testar erro de conexão:** trocar temporariamente a porta da URL (ex.: 3307), executar, observar a mensagem de falha tratada (sem travar e sem revelar senha) e **restaurar a porta 3306** depois.
  - 💡 Como fazer: mude uma configuração por vez e anote o sintoma; é assim que se diferencia servidor desligado, porta errada, credencial inválida, banco inexistente e driver ausente.
- **23 — Evidências sem credenciais:** registrar script SQL, `pom.xml`, classes, captura da consulta e da execução, e atualizar README/GitHub **sem senhas**.

## Atividades integradoras

- **18.1 — Diagnóstico da primeira conexão:** ambiente preparado e conexão comprovada pela `PrimeiraConexao`, que imprime "Conexão estabelecida." e os produtos. Fluxo: programa Java → JDBC (`DriverManager`/`Connection`) → driver Connector/J → servidor MySQL → tabela `produtos`. Para reproduzir o teste basta registrar host, porta, nome do banco e usuário (sem a senha).
  - 💡 Como fazer: se falhar, diagnostique nesta ordem: servidor acessível? credenciais funcionam? banco existe? driver carregado?
- **18.2 — Consulta de catálogo persistente:** tabela didática com registros e consulta parametrizada apresentando os resultados no terminal (`PrimeiraConexao`). Comparando com o `ArrayList` das aulas anteriores: antes os produtos eram criados no código a cada execução e sumiam ao fechar; agora eles ficam gravados no MySQL, sobrevivem ao reinício e podem ser consultados com SQL (filtros, ordenação) sem recompilar o programa.
  - 💡 Como fazer: o parâmetro `estoque >= ?` já prepara o uso de filtros informados pelo usuário, sempre via `setInt`/`setString`, nunca concatenando.
- **18.3 — Diagnóstico de falhas (teórica):** procedimento para "conexão recusada": 1) o serviço MySQL está iniciado? 2) host e porta da URL estão certos (padrão 3306)? 3) usuário/senha e privilégios estão válidos (erro "Access denied")? 4) o banco `techstore_aula21` existe ("Unknown database")? 5) a tabela foi criada no schema certo ("Table does not exist")? 6) o Connector/J está no projeto ("No suitable driver")? Registrar o diagnóstico sem publicar informações sensíveis.
  - 💡 Como fazer: altere uma configuração por vez; mudar várias ao mesmo tempo esconde a causa real.

## Desafios

- **Desafio intermediário — Primeira conexão TechStore (obrigatório)** — `banco/techstore_aula21.sql` + `desafio-intermediario/`: banco MySQL com tabela `produtos` e três registros, programa Maven que conecta, consulta e apresenta os produtos com `PreparedStatement` e `ResultSet`, `try-with-resources`, `SQLException` tratada e credenciais fora do código. Entrega: script SQL, projeto Java, instruções de execução (acima), evidência da consulta (captura ao executar) e este README.
  - 💡 Como fazer: rode primeiro o script SQL, confira o `SELECT` no Workbench e só então execute o Java — assim você sabe se o problema é banco ou código.
- **Desafio avançado — Catálogo persistente com DAO (opcional)** — `desafio-avancado/`: conexão separada em `ConexaoBanco`, acesso aos dados em `ProdutoDao` (inserir e listar com `PreparedStatement`), Model validando nome/estoque, View textual e Controller coordenando (MVC da Aula 19). Inserção pelos argumentos do programa (ex.: `Headset 7`); consultar de novo após reiniciar comprova a persistência. Reutilizar a View Swing da Aula 20 é opcional e não foi necessário aqui.
  - 💡 Como fazer: teste em três execuções — listar, inserir e listar, fechar e listar de novo. Se o produto continua lá, está persistido no MySQL.

## Erros frequentes (diagnóstico rápido)

| Sintoma | Causa provável | Verificação |
|---|---|---|
| No suitable driver | Driver ausente no classpath | Conferir Maven e Connector/J |
| Communications link failure | Servidor, porta ou rede | Testar o serviço MySQL |
| Access denied | Usuário, senha ou permissão | Validar credenciais e privilégios |
| Unknown database | Banco inexistente ou nome incorreto | Conferir `CREATE DATABASE` |
| Table does not exist | Tabela não criada ou schema errado | Conferir `USE` e as tabelas |
| SQLException em consulta | SQL, tipos ou permissão | Revisar o SQL e a mensagem |

## Conceitos-chave

- Persistência: dado gravado sobrevive ao fechamento do programa
- JDBC é a API, Connector/J é o driver, MySQL é o servidor
- `PreparedStatement` sempre, concatenação de SQL nunca
- `try-with-resources` fecha tudo; credencial só em variável de ambiente
