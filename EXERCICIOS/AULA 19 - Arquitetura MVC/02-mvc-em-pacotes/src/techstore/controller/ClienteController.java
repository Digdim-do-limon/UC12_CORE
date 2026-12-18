/*
 * AULA 19 - EXERCÍCIO PRÁTICO 20 + ATIVIDADE INTEGRADORA 17.2
 *
 * Enunciado resumido: criar o Controller para consulta de cliente (20).
 * Junto com o ProdutoController, forma a consulta simples de produtos e
 * clientes da atividade integradora 17.2 (cadastro e consulta): Model
 * encapsulado, View textual e Controller de coordenação.
 *
 * Papel no MVC: CONTROLLER (pacote techstore.controller).
 */
package techstore.controller;

import techstore.model.Cliente;
import techstore.view.ClienteView;

public class ClienteController {

    private Cliente cliente;
    private ClienteView view;

    public ClienteController(Cliente cliente, ClienteView view) {
        this.cliente = cliente;
        this.view = view;
    }

    // Caso de uso: consultar os dados do cliente.
    public void consultarCliente() {
        view.mostrarCliente(cliente);
    }
}
