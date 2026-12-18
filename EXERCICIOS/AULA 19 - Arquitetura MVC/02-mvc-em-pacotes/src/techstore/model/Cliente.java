/*
 * AULA 19 - EXERCÍCIO PRÁTICO 18
 *
 * Enunciado resumido: criar a classe Cliente no Model.
 *
 * Papel no MVC: MODEL (pacote techstore.model). Guarda os dados do
 * cliente de forma encapsulada e valida o básico na criação: nome
 * preenchido e e-mail contendo "@". A validação fica junto dos dados,
 * não espalhada pelas telas.
 */
package techstore.model;

public class Cliente {

    private String nome;
    private String email;

    public Cliente(String nome, String email) {
        if (nome == null || nome.isBlank()
                || email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Dados inválidos para o cliente.");
        }
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}
