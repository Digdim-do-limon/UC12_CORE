/*
 * AULA 19 - EXERCÍCIO PRÁTICO 19
 *
 * Enunciado resumido: criar a View de apresentação de clientes.
 *
 * Papel no MVC: VIEW textual (pacote techstore.view). Apenas exibe os
 * dados do cliente recebidos do Controller.
 */
package techstore.view;

import techstore.model.Cliente;

public class ClienteView {

    public void mostrarCliente(Cliente cliente) {
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("E-mail: " + cliente.getEmail());
    }
}
