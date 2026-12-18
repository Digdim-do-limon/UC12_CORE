-- AULA 21 - EXERCÍCIOS PRÁTICOS 11 A 14 + DESAFIO INTERMEDIÁRIO
-- Script de criação do banco didático da TechStore.
-- Execute no MySQL Workbench (ou cliente SQL equivalente) com uma conta
-- que tenha permissão para criar banco e tabela, apenas em ambiente de
-- laboratório. Não execute DROP DATABASE sem autorização.
--
-- Atenção: rodar o script de novo acrescenta novas linhas pelos INSERTs.
-- Para uma base limpa, use um banco didático novo ou confira os
-- registros existentes antes de repetir a inserção.

-- Exercício 11: criar o banco techstore_aula21.
CREATE DATABASE IF NOT EXISTS techstore_aula21;
USE techstore_aula21;

-- Exercício 12: tabela produtos com chave primária.
-- A restrição CHECK impede estoque negativo no banco, como proteção
-- adicional às validações do Model (não as substitui).
CREATE TABLE IF NOT EXISTS produtos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    estoque INT NOT NULL,
    CONSTRAINT chk_estoque CHECK (estoque >= 0)
);

-- Exercício 13: inserir produtos usando SQL.
-- O desafio intermediário pede pelo menos três registros.
INSERT INTO produtos (nome, estoque)
VALUES ('Mouse', 10), ('Teclado', 5), ('Monitor', 3);

-- Exercício 14: executar SELECT e conferir os registros.
SELECT id, nome, estoque FROM produtos ORDER BY id;
