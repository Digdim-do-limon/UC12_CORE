/*ATIVIDADES PRÁTICAS
ATIVIDADE 01 – CATÁLOGO INICIAL DA TECHSTORE
Objetivo
Praticar criação e leitura de arrays.
Tempo Estimado
15 minutos
Contexto Profissional
A TechStore está iniciando o cadastro de uma nova linha de acessórios para gamers.
O gerente comercial solicitou uma demonstração rápida para validar a estrutura do futuro 
sistema de catálogo.
Como o banco de dados ainda não está pronto, os produtos serão armazenados 
temporariamente em memória.
Requisitos
Cadastrar:
• Mouse Gamer
• Teclado Mecânico
• Headset RGB
• Webcam Full HD
• Monitor Gamer
O sistema deverá exibir todos os produtos cadastrados.
Conhecimentos Utilizados
☑ Arrays
☑ Variáveis
☑ FOR
Evidência Esperada
Catálogo completo exibido na tela. */
public class aula11atividade1 {
    public static void main(String[] args) {
        String[] produtos = new String[5];
        produtos[0] = "Mouse Gamer";
        produtos[1] = "Teclado Mecânico";
        produtos[2] = "Headset RGB";
        produtos[3] = "Webcam Full HD";
        produtos[4] = "Monitor Gamer";

        System.out.println("Catálogo de Produtos da TechStore:");
        for (int i = 0; i < produtos.length; i++) {
            System.out.println((i + 1) + ". " + produtos[i]);
        }
    }
}