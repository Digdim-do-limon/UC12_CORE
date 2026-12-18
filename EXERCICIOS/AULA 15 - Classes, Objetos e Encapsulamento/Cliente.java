/*
 * AULA 15 - CLASSES, OBJETOS E ENCAPSULAMENTO
 * Exercicio 04: Criar classe Cliente.
 * Exercicio 05: Adicionar quatro atributos.
 * Exercicio 06: Criar construtor.
 * Exercicio 07: Criar getters.
 * Exercicio 08: Criar setters.
 * Tambem faz parte da Atividade Integradora 02 (Modelagem da Classe
 * Cliente) e dos desafios intermediario e avancado.
 *
 * Modelagem da TechStore (material da aula):
 *   Cliente: nome, email, telefone e cpf.
 *
 * Encapsulamento: os atributos sao private (protegidos). Quem esta
 * fora da classe so acessa os dados pelos metodos publicos
 * get...() (ler) e set...() (alterar).
 */
public class Cliente {

    // Atributos (caracteristicas do cliente) - private = encapsulados
    private String nome;
    private String email;
    private String telefone;
    private String cpf;

    // Construtor: metodo especial chamado na criacao do objeto.
    // Garante que o cliente ja "nasca" com os dados preenchidos.
    // O "this." diferencia o atributo do parametro com o mesmo nome.
    public Cliente(String nome, String email, String telefone, String cpf) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cpf = cpf;
    }

    // Getters: permitem LER os atributos encapsulados
    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getCpf() {
        return cpf;
    }

    // Setters: permitem ALTERAR os atributos encapsulados
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Metodo de comportamento: exibe as informacoes do cliente
    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("Telefone: " + telefone);
        System.out.println("CPF: " + cpf);
    }
}
