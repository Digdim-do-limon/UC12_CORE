import java.util.Scanner;

/* DESAFIO DA AULA
Contexto Profissional
A TechStore deseja automatizar a concessão de benefícios para clientes fidelizados.
Objetivo
Criar um programa capaz de:
• Receber valor acumulado de compras.
• Classificar automaticamente o cliente.
Regras
Valor de Compras Categoria
Acima de R$ 5.000 Ouro
Acima de R$ 2.000 Prata
Demais casos Bronze
Requisitos Obrigatórios
☑ Utilizar if.
☑ Utilizar else if.
☑ Utilizar else.
☑ Exibir categoria do cliente.
☑ Código organizado.*/

public class desafioaula9{

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double categoria;

        System.out.println("informe o valor de sua compra:");
        categoria = ler.nextDouble();


        if(categoria > 5000) {
            System.out.println(" sua categoria é ouro");
            
        } else if(categoria > 2000){
            System.out.println(" sua categoria é prata");

    
        }else{
            System.out.println(" tu é bronze");

        }
            




       
        










    }

























}