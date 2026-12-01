

/*Atividade 01 – Verificação de Maioridade
Objetivo
Aplicar a estrutura if.
Tempo Estimado
15 minutos
Passo a Passo
Criar uma variável idade.
Exibir uma mensagem apenas se idade for maior ou igual a 18.
Evidência Esperada
Utilização correta da estrutura if */
import java.util.Scanner;
public class aula9exercicio1{
    public static void main(String[]args){
        Scanner ler = new Scanner(System.in);
        int idade;

        System.out.println(" informe sua idade:");
        idade = ler.nextInt();

        if (idade >= 18) {
            System.out.println(" voce é maior de idade");
            
        } 
        else{
            System.out.println("voce é menor de idade");
        }

    }


}